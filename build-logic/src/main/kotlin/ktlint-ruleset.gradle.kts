import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import org.gradle.api.provider.Property
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

abstract class KtlintRulesetExtension {
    abstract val version: Property<String>
    abstract val includeKotlinxExcludes: Property<Boolean>
    abstract val addEc4jCoreConstraint: Property<Boolean>
}

plugins {
    id("java") // Java support
    id("org.jetbrains.kotlin.jvm") // Kotlin support
    id("com.gradleup.shadow")
}

repositories {
    // Prevent that snapshot artifacts can be used for ktlint versions that have not been released officially
    mavenCentral()
}

val rulesetExtension =
    extensions
        .create(
            "ktlintRuleset",
            KtlintRulesetExtension::class,
        ).apply {
            includeKotlinxExcludes.convention(true)
            addEc4jCoreConstraint.convention(false)
        }

kotlin {
    jvmToolchain(17)
    compilerOptions {
        apiVersion.set(KotlinVersion.KOTLIN_2_2)
    }
}

afterEvaluate {
    val ktlintVersion =
        rulesetExtension.version.orNull
            ?: error("ktlintRuleset.version is required")
    val ktlintArtifactGroup =
        if (ktlintVersion.startsWith("1.")) {
            "com.pinterest.ktlint"
        } else {
            "io.github.ktlint.core"
        }
    val includeKotlinxExcludes = rulesetExtension.includeKotlinxExcludes.getOrElse(true)
    val addEc4jCoreConstraint = rulesetExtension.addEc4jCoreConstraint.getOrElse(false)
    // For example, rename "2.0.0-SNAPSHOT" to "2_0_0_SNAPSHOT"
    val relocateSuffix = "V" + ktlintVersion.replace('.', '_').replace('-', '_')

    dependencies {
        implementation("$ktlintArtifactGroup:ktlint-ruleset-standard:$ktlintVersion")

        if (addEc4jCoreConstraint) {
            constraints {
                implementation("org.ec4j.core:ec4j-core:1.2.0") {
                    because("Allows '.editorconfig' properties to be defined without any value")
                }
            }
        }
    }

    tasks.withType<ShadowJar>().configureEach {
        if (ktlintVersion.startsWith("1.")) {
            // Ktlint 1.x rules are compiled against the shaded packages of the embeddable Kotlin compiler. Ktlint 2.x provides the same
            // classes (and the backward compatibility API) under their original `com.intellij` packages, which ktlint-lib relocates to
            // `shadow.com.intellij`.
            relocate("org.jetbrains.kotlin.com.intellij", "shadow.com.intellij")
            relocate("org.jetbrains.kotlin.com.google", "shadow.com.google")
            relocate("org.jetbrains.kotlin.it.unimi", "shadow.it.unimi")
        }

        relocate(
            "$ktlintArtifactGroup.ruleset.standard",
            "io.github.ktlint.intellij.ruleset.standard.$relocateSuffix",
        )

        // Cannot use the minimize-block as that would build a fat jar. The GitHub runner has too little diskspace to build the project if a
        // fat jar is built for each version of the ktlint rulesets. Also, the non-ktlint dependencies will not be used in the final ktlint-lib
        // jar as the files of the latest ruleset will be used instead.
        // The Kotlin Analysis API (Ktlint 2.x) bundles IntelliJ platform classes. These are provided by ktlint-lib (relocated) and must not
        // end up unrelocated on the plugin classpath as they clash with the classes of the IDE.
        exclude("com/intellij/**")
        exclude("com/google/**")
        exclude("it/unimi/**")
        exclude("dev/**")
        exclude("gnu/**")
        exclude("io/github/oshai/**")
        exclude("javaslang/**")
        exclude("kotlin/**")
        if (includeKotlinxExcludes) {
            exclude("kotlinx/**")
        }
        exclude("messages/**")
        exclude("misc/**")
        exclude("org/**")
    }
}
