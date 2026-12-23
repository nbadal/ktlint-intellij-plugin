<!-- Keep a Changelog guide -> https://keepachangelog.com -->

# ktlint-intellij-plugin Changelog

## [Unreleased]

## [0.33.0] - 2026-12-23

- Add support for Ktlint 2.0.0 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/930  
  IMPORTANT: Support for Ktlint rulesets prior to 1.3.0 has been dropped as those rulesets cannot be executed with Ktlint 2.0.0.
- Fix url to Ktlint repository by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/920
- Resolve deprecate usages of DaemonCodeAnalyzer restart function by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/919
- Bump io.mockk:mockk to 1.14.13 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/926
- Bump gradle-wrapper to 9.9.4 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/927
- Bump gradle/actions to 6.5.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/928
- Bump org.jetbrains.kotlin.jvm to 2.5.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/925
- Bump org.jetbrains.qodana from 2026.3.2 to 2026.3.4 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/932
- Bump org.jetbrains.qodana to 2026.3.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/924

## [[0.33.0-beta-1.2026-12-18]_06-23-56] - 2026-12-18

- Add support for Ktlint 2.0.0 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/930  
  IMPORTANT: Support for Ktlint rulesets prior to 1.3.0 has been dropped as those rulesets cannot be executed with Ktlint 2.0.0.
- Fix url to Ktlint repository by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/920
- Resolve deprecate usages of DaemonCodeAnalyzer restart function by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/919
- Bump org.jetbrains.qodana to 2026.3.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/924
- Bump io.mockk:mockk to 1.14.13 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/926
- Bump gradle-wrapper to 9.9.4 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/927
- Bump gradle/actions to 6.5.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/928
- Bump org.jetbrains.kotlin.jvm to 2.5.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/925

## [0.32.0] - 2026-12-06

- Performance improvements by @halotukozak in https://github.com/nbadal/ktlint-intellij-plugin/pull/904
- Violations not shown in "manual" mode on IDEA 2025.3 and before by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/908
- Create combined intention when multiple quick fixes are possible by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/910
- Remove github workflow 'update-gradle-wrapper` as dependabot also takes care of this by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/915
- Enable JetBrains Marketplace error report submitter by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/918
- Bump io.mockk:mockk to 1.14.12 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/911
- Bump org.jetbrains.intellij.platform to 2.20.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/912
- Bump org.jetbrains.qodana to 2026.3.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/916
- Bump gradle-wrapper to 9.9.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/917
- @halotukozak made their first contribution in https://github.com/nbadal/ktlint-intellij-plugin/pull/904

## [[0.32.0-beta-1.2026-11-24]_15-41-41] - 2026-11-24

- Performance improvements by @halotukozak in https://github.com/nbadal/ktlint-intellij-plugin/pull/904
- Violations not shown in "manual" mode on IDEA 2025.3 and before by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/908
- Create combined intention when multiple quick fixes are possible by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/910
- Remove github workflow 'update-gradle-wrapper` as dependabot also takes care of this by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/915
- Enable JetBrains Marketplace error report submitter by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/918
- Bump io.mockk:mockk to 1.14.12 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/911
- Bump org.jetbrains.intellij.platform to 2.20.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/912
- Bump org.jetbrains.qodana to 2026.3.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/916
- Bump gradle-wrapper to 9.9.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/917
- @halotukozak made their first contribution in https://github.com/nbadal/ktlint-intellij-plugin/pull/904

## [0.31.0] - 2026-11-09

- Update max IDE build to 263.* (263) by @github-actions[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/880
- Bump com.gradleup.shadow to 8.3.11 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/855
- Bump actions/setup-java to 6 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/878
- Bump org.slf4j:slf4j-api to 2.0.20 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/888
- Bump org.jetbrains.kotlin.jvm to 2.4.21 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/895
- Bump org.jetbrains.intellij.platform to 2.19.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/886
- Bump org.jetbrains.qodana to 2026.2.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/896
- Bump org.jetbrains.kotlinx.kover to 0.9.11 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/898
- Bump gradle-wrapper to 9.8.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/899
- Bump gradle/actions to 6.4.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/902
- Bump org.jetbrains.kotlinx.kover to 0.9.9 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/868
- Bump gradle/actions to 6.3.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/872
- Bump gradle-wrapper to 9.7.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/877
- Bump org.jetbrains.qodana to 2026.2.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/881
- Bump org.slf4j:slf4j-api to 2.0.19 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/882
- Bump org.jetbrains.kotlin.jvm to 2.4.20 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/883

## [[0.31.0-beta-1.2026-09-16]_11-58-38] - 2026-09-16

- Update max IDE build to 263.* (263) by @github-actions[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/880
- Bump com.gradleup.shadow to 8.3.11 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/855
- Bump org.jetbrains.kotlinx.kover to 0.9.9 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/868
- Bump gradle/actions to 6.3.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/872
- Bump gradle-wrapper to 9.7.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/877
- Bump actions/setup-java to 6 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/878
- Bump org.jetbrains.qodana to 2026.2.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/881
- Bump org.slf4j:slf4j-api to 2.0.19 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/882
- Bump org.jetbrains.kotlin.jvm to 2.4.20 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/883

## [0.30.5] - 2026-07-17

- Update max IDE build to 262.* (262) by @github-actions[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/832
- Fix tests by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/807
- Consolidate and reorganize README/doc files by @nbadal in https://github.com/nbadal/ktlint-intellij-plugin/pull/788
- Remove plugin version number from error message by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/841
- Trim memory of Ktlint Rule Engine only when it is initialized. by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/842
- Update KtLint links to ktlint.github.io by @Yqloss in https://github.com/nbadal/ktlint-intellij-plugin/pull/843
- Remove workaround with property "pluginName_" by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/863
- Bump actions/upload-artifact to 7 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/809
- Bump jtalk/url-health-check-action to 5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/821
- Bump gradle/actions to 6 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/822
- Bump org.jetbrains.kotlinx.kover to 0.9.8 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/823
- Bump io.mockk:mockk to 1.14.11 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/836
- Bump org.slf4j:slf4j-api to 2.0.18 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/838
- Bump gradle-wrapper to 9.5.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/837
- Bump codecov/codecov-action to 7 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/839
- Bump org.jetbrains.kotlin.jvm to 2.4.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/840
- Bump org.jetbrains.qodana from to 2026.1.3 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/844
- Update Gradle Wrapper to 9.6.1 by @github-actions[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/850
- Bump actions/checkout to 7 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/845
- Bump actions/cache to 6 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/848
- Update platformVersion to 2025.1.7.1 and pluginSinceBuild to 251 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/861
- Bump org.jetbrains.intellij.platform to 2.18.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/857
- @Yqloss made their first contribution in https://github.com/nbadal/ktlint-intellij-plugin/pull/843

## [0.30.4] - 2026-02-04

- Add RelocatingClassLoader to fix custom ruleset JARs by @haysmike in https://github.com/nbadal/ktlint-intellij-plugin/pull/799
- Update min IDE build to 251.*
- Update max IDE build to 261.* by @github-actions[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/787
- Hoist ruleset logic to build-logic extension by @nbadal in https://github.com/nbadal/ktlint-intellij-plugin/pull/790
- Make check-release run more intelligently locally by @nbadal in https://github.com/nbadal/ktlint-intellij-plugin/pull/789
- Add script to check ruleset version coverage by @nbadal in https://github.com/nbadal/ktlint-intellij-plugin/pull/791
- Fix failing runs of update-gradle-wrapper by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/797
- Bump org.assertj:assertj-core to 3.27.7 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/785
- Bump gradle-wrapper from 8.14.3 to 9.3.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/792
- Update Gradle Wrapper from 9.3.0 to 9.3.1 by @github-actions[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/798
- @haysmike made their first contribution in https://github.com/nbadal/ktlint-intellij-plugin/pull/799

## [[0.30.2-beta.2025-12-17]_07-09-04] - 2025-12-17

- Add Ktlint ruleset version 1.7.2 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/777

## [0.30.1] - 2025-12-02

- Fix notification group by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/761
- Reset Ktlint ".editorconfig" cache on reset of KtlintRuleEngine by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/762
- Bump org.jetbrains.qodana from 2025.2.1 to 2025.2.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/751

## [0.30.0] - 2025-11-23

- Store/read ktlint version in property file for synchronisation with other Ktlint integration by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/744
- Reconfigure ktlint when switching projects by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/739
- Assign notification to different notification groups for better customizability by user by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/754
- Add Ktlint ruleset 1.8.0 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/755
- Bump actions/checkout to 5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/703
- Bump org.jetbrains.qodana to 2025.2.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/706
- Bump actions/setup-java to 5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/709
- Update max IDE build to 253.* by @github-actions[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/714
- Change platform type from IC to IU by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/716
- Bump gradle/actions to 5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/719
- Bump io.mockk:mockk to 1.14.6 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/720
- Bump org.jetbrains.kotlinx.kover 0.9.3 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/726
- Bump Gradle Wrapper to 8.14.3 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/730
- Limit the number of IDEA versions that are verified in GitHub build by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/735
- Bump actions/upload-artifact from 4 to 5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/736
- Bump org.junit.jupiter:junit-jupiter 6.0.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/741
- Bump org.junit.platform:junit-platform-launcher 6.0.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/742
- Bump org.jetbrains.intellij.platform to 2.10.4 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/740
- Bump org.jetbrains.kotlin.jvm to 2.2.21 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/733
- Bump org.jetbrains.intellij.platform to 2.9.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/712
- Bump org.jetbrains.kotlin.jvm from 2.2.20 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/713
- Bump org.jetbrains.kotlinx.kover to 0.9.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/715

## [[0.30.0-beta-2.2025-11-09]_18-35-57] - 2025-11-09

- Store/read ktlint version in property file for synchronisation with other Ktlint integration by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/744
- Reconfigure ktlint when switching projects by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/739
- Bump actions/checkout to 5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/703
- Bump org.jetbrains.qodana to 2025.2.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/706
- Bump actions/setup-java to 5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/709
- Update max IDE build to 253.* by @github-actions[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/714
- Change platform type from IC to IU by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/716
- Bump gradle/actions to 5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/719
- Bump io.mockk:mockk to 1.14.6 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/720
- Bump org.jetbrains.kotlinx.kover 0.9.3 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/726
- Bump Gradle Wrapper to 8.14.3 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/730
- Limit the number of IDEA versions that are verified in GitHub build by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/735
- Bump actions/upload-artifact from 4 to 5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/736
- Bump org.junit.jupiter:junit-jupiter 6.0.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/741
- Bump org.junit.platform:junit-platform-launcher 6.0.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/742
- Bump org.jetbrains.intellij.platform to 2.10.4 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/740
- Bump org.jetbrains.kotlin.jvm to 2.2.21 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/733
- Bump org.jetbrains.intellij.platform to 2.9.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/712
- Bump org.jetbrains.kotlin.jvm from 2.2.20 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/713
- Bump org.jetbrains.kotlinx.kover to 0.9.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/715

## [[0.30.0-beta-1.2025-10-11]_14-19-31] - 2025-10-11

- Bump actions/checkout to 5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/703
- Bump org.jetbrains.qodana to 2025.2.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/706
- Bump actions/setup-java to 5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/709
- Bump org.jetbrains.intellij.platform to 2.9.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/712
- Bump org.jetbrains.kotlin.jvm from 2.2.20 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/713
- Update max IDE build to 253.* by @github-actions[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/714
- Bump org.jetbrains.kotlinx.kover to 0.9.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/715
- Change platform type from IC to IU by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/716

## [[0.30.0-dev-1.2025-10-06]_18-30-17] - 2025-10-06

- Bump actions/checkout to 5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/703
- Bump org.jetbrains.qodana to 2025.2.1 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/706
- Bump actions/setup-java to 5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/709
- Bump org.jetbrains.intellij.platform to 2.9.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/712
- Bump org.jetbrains.kotlin.jvm from 2.2.20 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/713
- Update max IDE build to 253.* by @github-actions[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/714
- Bump org.jetbrains.kotlinx.kover to 0.9.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/715
- Change platform type from IC to IU by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/716

## [0.29.0] - 2025-08-19

- Add support for ktlint editorconfig properties by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/697
- Bump org.jetbrains.intellij.platform to 2.7.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/694
- Bump org.jetbrains.changelog to 2.4.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/701

### What's Changed

- Add support for ktlint editorconfig properties by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/697

## [[0.29.0-beta-1.2025-08-04]_16-04-24] - 2025-08-04

### What's Changed

- Add support for ktlint editorconfig properties by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/697

## [0.28.0] - 2025-07-21

### What's Changed

- Upgrade ktlint to version 1.7.0 by @sake in https://github.com/nbadal/ktlint-intellij-plugin/pull/686
- Upgrade ktlint to version 1.7.1 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/691
- Bump org.junit.platform:junit-platform-launcher to 1.13.4 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/689
- Bump org.junit.jupiter:junit-jupiter 5.13.4 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/690
- Bump org.jetbrains.kotlin.jvm to 2.2.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/680
- Bump io.mockk:mockk to 1.14.5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/685
- Bump org.junit.jupiter:junit-jupiter from 5.13.1 to 5.13.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/682
- Bump org.junit.platform:junit-platform-launcher to 1.13.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/681

## [[0.28.0-beta-1.2025-07-17]_18-59-19] - 2025-07-17

### What's Changed

- Upgrade ktlint to version 1.7.0 by @sake in https://github.com/nbadal/ktlint-intellij-plugin/pull/686
- Bump org.junit.jupiter:junit-jupiter from 5.13.1 to 5.13.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/682
- Bump org.junit.platform:junit-platform-launcher to 1.13.2 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/681
- Bump org.jetbrains.kotlin.jvm to 2.2.0 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/680
- Bump io.mockk:mockk to 1.14.5 by @dependabot[bot] in https://github.com/nbadal/ktlint-intellij-plugin/pull/685

## [0.27.1] - 2025-05-30

### What's Changed

- Fix loading custom ruleset jar (broken since 0.27.0) by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/673

## [0.27.0] - 2025-05-28

### What's Changed

- Upgrade Ktlint to 1.6.0 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/668
- Update max IDE build to 252.* by @github-actions in https://github.com/nbadal/ktlint-intellij-plugin/pull/663
- Bump io.mockk:mockk from 1.14.0 to 1.14.2 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/659
- Bump org.jetbrains.qodana to 2025.1.1 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/660
- Bump org.jetbrains.intellij.platform to 2.6.0 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/662
- Bump org.gradle.toolchains.foojay-resolver-convention to 1.0.0 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/667
- Bump org.jetbrains.kotlin.jvm from 2.1.20 to 2.1.21 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/661
- Bump org.ec4j.core:ec4j-core from 1.1.0 to 1.1.1 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/665

## [0.26.1] - 2025-04-20

### What's Changed

- Update max IDE build to 251.* by @github-actions in https://github.com/nbadal/ktlint-intellij-plugin/pull/620
- Drop support of Ktlint ruleset 0.50.0 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/commit/a35218b07906cb7dd0f5fa95772a4ea1357fcf44
- Set projectName explicitly to ktlint by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/618
- Shadow all packages of "org.jetbrains" and "org.intellij" by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/621
- Refactor - Rename directory "plugin" to "ktlint-plugin" by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/622
- Fix script create-ktlint-plugin-zip.sh by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/623
- Minimize ruleset jars by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/651
- Remove rollbar integration by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/648

### Dependency updates

- Bump org.jetbrains.kotlin.jvm to 2.1.20 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/639
- Bump org.jetbrains.intellij.platform to 2.5.0 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/642
- Bump org.jetbrains.kotlinx.kover to 0.9.1 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/615
- Bump org.slf4j:slf4j-api to 2.0.17 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/633
- Bump org.junit.platform:junit-platform-launcher to 1.12.2 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/649
- Bump io.mockk:mockk to 1.14.0 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/647
- Bump org.gradle.toolchains.foojay-resolver-convention to 0.10.0 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/646
- Bump org.junit.jupiter:junit-jupiter to 5.12.2 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/650

## [0.26.0] - 2025-01-07

### What's Changed

- Add constraint on ec4j-core in ktlint ruleset until 1.3.1 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/599
- Add ktlint 1.5.0 ruleset by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/601
- Remove obsolete annotation lib by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/602

### Dependency updates

- Bump codecov/codecov-action from 4 to 5 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/591
- Bump com.github.gmazzo.buildconfig from 5.5.0 to 5.5.1 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/594
- Bump org.jetbrains.kotlin.jvm from 2.0.21 to 2.1.0 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/595
- Bump org.gradle.toolchains.foojay-resolver-convention from 0.8.0 to 0.9.0 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/596
- Bump org.jetbrains.kotlinx.kover from 0.8.3 to 0.9.0 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/600
- Bump org.junit.jupiter:junit-jupiter from 5.11.3 to 5.11.4 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/605
- Bump org.junit.platform:junit-platform-launcher from 1.11.3 to 1.11.4 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/604
- Upgrade to intellij platform plugin v2 (to 2.2.1) by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/607
- Bump io.mockk:mockk from 1.13.13 to 1.13.14 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/606
- Bump org.jetbrains.qodana from 2024.2.3 to 2024.3.4 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/609

## [0.25.0] - 2024-11-14

### What's Changed

- Update max IDE build to 243.* by @github-actions in https://github.com/nbadal/ktlint-intellij-plugin/pull/569
- Refactor settings screen by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/571
- Add application setting to hide ktlint banner when project is not initialized @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/555
- Set property that it is ensured that the plugin works in K2 mode starting from Idea version 2024.2.1 or newer @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/505
- Ktlint 1.4.1 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/commit/7154aa19610ef730f67c6dad64859004f4c4b898

### Dependency updates

- Bump org.jetbrains.kotlinx.kover from 0.8.2 to 0.8.3 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/556
- Bump org.slf4j:slf4j-api from 2.0.13 to 2.0.16 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/561
- Bump gradle/actions from 3 to 4 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/557
- Bump org.jetbrains.kotlin.jvm from 2.0.10 to 2.0.20 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/564
- Bump com.rollbar:rollbar-java from 1.10.0 to 1.10.3 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/567
- Bump peter-evans/create-pull-request 7 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/566
- Bump com.github.gmazzo.buildconfig to 5.5.0 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/570
- Bump io.mockk:mockk to 1.13.13 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/579
- Bump org.jetbrains.kotlin.jvm to 2.0.21 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/581
- Bump org.jetbrains:annotations to 26.0.1 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/582
- Bump org.junit.jupiter:junit-jupiter to 5.11.3 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/584
- Bump org.junit.platform:junit-platform-launcher to 1.11.3 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/585

## [0.24.1] - 2024-07-23

### What's Changed

- Fix reference for ruleset version `1.3.0` by  @paul-dingemans in #551

### Dependencies upgrades

- Bump com.github.gmazzo.buildconfig from 5.3.5 to 5.4.0 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/549
- Bump io.mockk:mockk from 1.13.11 to 1.13.12 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/552

## [0.24.0] - 2024-07-09

### What's Changed

- Upgrade ktlint to 1.3.1 / add ktlint ruleset 1.3.1 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/547

### Dependency upgrades

- Bump org.jetbrains.intellij from 1.17.3 to 1.17.4 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/538
- Bump org.junit.platform:junit-platform-launcher from 1.10.2 to 1.10.3 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/541
- Bump org.junit.jupiter:junit-jupiter from 5.10.2 to 5.10.3 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/542
- Bump org.jetbrains.changelog from 2.2.0 to 2.2.1 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/545
- Bump org.jetbrains.kotlinx.kover from 0.7.6 to 0.8.2 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/543
- Bump org.jetbrains.kotlin.jvm from 1.9.24 to 2.0.0 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/548

## [0.23.0] - 2024-06-11

### What's Changed

- Upgrade ktlint to `1.3.0` by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/#487
- Support multiple versions of ktlint standard ruleset by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/#487
- Reformat a selection instead of entire file by @paul-dingemans (https://github.com/nbadal/ktlint-intellij-plugin/pull/503)
- Display links to popular external rulesets, ktlint, and ktlint plugin page by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/518
- Support correcting individual lint violations by @paul-dingemans (https://github.com/nbadal/ktlint-intellij-plugin/pull/533)
- Update max IDE build to 242.* by @paul-dingemans (https://github.com/nbadal/ktlint-intellij-plugin/pull/523)
- Upgrade minimum platform version to 2022.3 / Java 17 by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/516

## [0.22.0] - 2024-04-07

### What's Changed

- Upgrade to Intellij IDEA 2024.1

### Dependency updates

- Bump org.jetbrains.intellij from 1.17.2 to 1.17.3 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/#494
- Bump JetBrains/qodana-action from 2023.3.1 to 2023.3.2 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/#491
- Bump gradle/wrapper-validation-action from 2.1.1 to 2.1.2 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/#488
- Bump org.jetbrains.kotlin.jvm from 1.9.22 to 1.9.23 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/#484

## [0.21.0] 2024-03-03

### What's Changed

- Reload KtLintRuleEngine when changing the rule sets by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/429
- Highlight a ktlint violation as warning except in distract-free mode, and it can not be autocorrected by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/437
- Relocate all packages from "org.jetbrains" by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/445
- Relocate packages more fine grained by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/454
- Remove plugin verifier script as it is integrated in plugin build by @paul-dingemans in https://github.com/nbadal/ktlint-intellij-plugin/pull/455

### Dependency updates

- Bump actions/cache from 3 to 4 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/450
- Bump com.github.gmazzo.buildconfig from 5.1.0 to 5.3.5 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/427
- Bump io.mockk:mockk from 1.13.8 to 1.13.9 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/439
- Bump JetBrains/qodana-action from 2023.3.0 to 2023.3.1 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/453
- Bump ktlint from 1.1.0 to 1.1.1 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/442
- Bump org.gradle.toolchains.foojay-resolver-convention from 0.7.0 to 0.8.0 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/448
- Bump org.jetbrains.intellij from 1.16.1 to 1.17.0 by @dependabot in https://github.com/nbadal/ktlint-intellij-plugin/pull/452

## [0.20.0] - 2023-12-26

### Changed

- Upgrade KtLint to 1.1.0
- Rework UI and UX
- Plugin can either be run in 'distract free' mode or 'manual' mode.
- In 'distract free' mode, ktlint format is run automatically after Intellij IDEA format, and on save. Violations which can be autocorrected are grouped into 1 single warning showing the number of violations that will be autocorrected. Each violation that can not be autocorrected is shown as error.
- In 'manual' mode, ktlint format is never run automatically. All violations found are shown as error.
- Suppress KtLint violations using `@Suppress` annotation instead of `// ktlint-disable`. This functionality is not yet entire stable. So please raise issues when the `@Suppress` annotation is not inserted properly.
- Error handling is improved.
- Support for IDEA version 233.*

### Removed

- Removed flags and features no longer supported by KtLint 1.x

## [0.13.0] - 2023-08-23

### Changed

- Updated to IntelliJ platform 213-232

## [0.12.0] - 2023-02-03

### Changed

- Upgrade to ktlint 0.48.2
- Updated to IntelliJ platform 213-223

## [0.10.0]

### Changed

- Upgrade to ktlint 0.46.1

## [0.9.1]

### Added

- Support for IDE version 222.*

## [0.9.0]

### Changed

- Upgrade to ktlint 0.45.1

### Fixed

- Show error when ruleset exception is thrown (#188)
- Fix experimental rules not being included (#120)

## [0.8.3]

### Added

- Support for IDE version 221.*

### Changed

- Upgrade to ktlint 0.44.0

## [0.8.2]

### Added

- Support for IDE version 213.*

### Changed

- Upgrade to ktlint 0.43.2

## [0.8.1]

- Upgrade to ktlint 0.42.1

## [0.8.0]

### Changed

- Support for 212.*
- Upgrade to ktlint 0.42.0

### Fixed

- Java 11 dependencies

## [0.7.6]

### Fixed

- Custom rulesets using/comparing PSI classes will now work as intended

## [0.7.5]

### Added

- Manual action for triggering a format via Refactor menu
- Allow for formatting multiple files/folders at once via action

### Fixed

- "Undefined" action name in undo stack
- Annotator now correctly runs inside a read action
- End-of-file line disable comment miscalculation crash
- Crash when uncommitted PSI changes were blocking lint formatting

## [0.7.4]

### Changed

- Updated ktlint to 0.41.0
- Increased platform support to include 2021.1

## [0.7.3]

### Added

- Annotation type now has a "None" option for annotation-less linting

### Fixed

- Missing and duplicate tooltips in settings dialog

## [0.7.2]

### Fixed

- Issue where "Lint After Reformat" setting wasn't loaded from XML
- Shadowing issue that prevented ruleset jars from resolving properly

## [0.7.1]

### Fixed

- Fixed logic for detecting null virtual file / file not in project condition
- Use full path for files, only use project-relative path for baselines. 
  (This should address a bug with .editorconfig not being found in root dir)

## [0.7.0]

### Added

- Support for baseline XML file

## [0.6.1]

### Changed

- Updated ktlint to 0.40.0
- Update kotlin to 1.4.21
- Update internal plugins

## [0.6.0]

### Added

- Added support for 203.* IDEs

### Changed

- Updated internal plugin dependencies

### Fixed

- Fixed crash when ktlint reported a parsing exception.

## [0.5.0]

### Added

- Add post-format linter, with ability to disable via setting
- Add action to errors to allow disabling per-line via comment

### Changed

- Format action no longer appears for non-autocorrectable rules, since it doesn't address them.
- Include user-provided details in bug reports

### Fixed

- Issue where Kotlin fragments (inspector, templates, etc) were being linted

## [0.4.0]

### Added

- Add ability to disable a rule globally from an error annotation
- Add autocompletion to disabled rules field

## [0.3.0]

### Added

- Allow selection of multiple ruleset JARs
- Add github button to settings page
- Support error report submission

### Changed

- Enable ktlint by default on install
- Highlight the individual element specified by ktlint error, instead of the full line

## [0.2.0]

### Added

- Plugin setting for disabled rules
- Add support for .editorconfig
- Add setting for .editorconfig path override
- Add setting for Android mode
- Add setting for an external rule set JAR

### Changed

- Update ktlint to 0.39.0
- Opt-out of kotlint stdlib inclusion
- Load rule sets via classpath, instead of explicitly
- Dependency updates

## [0.1.0]

### Added

- Added action to format file from quick-fix menu of ktlint error annotations
- Added action to disable ktlint from annotations

## [0.0.2]

### Added

- MVP: plugin that runs ktlint scanner and provides annotations. Lots more to do!
- Initial scaffold created from [IntelliJ Platform Plugin Template](https://github.com/JetBrains/intellij-platform-plugin-template)

[Unreleased]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.33.0...HEAD
[0.33.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.33.0-beta-1.2026-12-18...v0.33.0
[0.33.0-beta-1.2026-12-18]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.32.0...v0.33.0-beta-1.2026-12-18
[0.32.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.32.0-beta-1.2026-11-24...v0.32.0
[0.32.0-beta-1.2026-11-24]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.31.0...v0.32.0-beta-1.2026-11-24
[0.31.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.31.0-beta-1.2026-09-16...v0.31.0
[0.31.0-beta-1.2026-09-16]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.30.5...v0.31.0-beta-1.2026-09-16
[0.30.5]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.30.4...v0.30.5
[0.30.4]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.30.2-beta.2025-12-17...v0.30.4
[0.30.2-beta.2025-12-17]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.30.1...v0.30.2-beta.2025-12-17
[0.30.1]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.30.0...v0.30.1
[0.30.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.30.0-beta-2.2025-11-09...v0.30.0
[0.30.0-dev-1.2025-10-06]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.29.0...v0.30.0-dev-1.2025-10-06
[0.30.0-beta-2.2025-11-09]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.30.0-beta-1.2025-10-11...v0.30.0-beta-2.2025-11-09
[0.30.0-beta-1.2025-10-11]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.30.0-dev-1.2025-10-06...v0.30.0-beta-1.2025-10-11
[0.29.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.29.0-beta-1.2025-08-04...v0.29.0
[0.29.0-beta-1.2025-08-04]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.28.0...v0.29.0-beta-1.2025-08-04
[0.28.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.28.0-beta-1.2025-07-17...v0.28.0
[0.28.0-beta-1.2025-07-17]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.27.1...v0.28.0-beta-1.2025-07-17
[0.27.1]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.27.0...v0.27.1
[0.27.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.26.1...v0.27.0
[0.26.1]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.26.0...v0.26.1
[0.26.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.25.0...v0.26.0
[0.25.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.24.1...v0.25.0
[0.24.1]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.24.0...v0.24.1
[0.24.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.23.0...v0.24.0
[0.23.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.22.0...v0.23.0
[0.22.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.21.0...v0.22.0
[0.21.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.20.0...v0.21.0
[0.20.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.13.0...v0.20.0
[0.13.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.12.0...v0.13.0
[0.12.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.10.0...v0.12.0
[0.11.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.10.0...v0.11.0
[0.10.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.9.1...v0.10.0
[0.9.1]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.9.0...v0.9.1
[0.9.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.8.3...v0.9.0
[0.8.3]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.8.2...v0.8.3
[0.8.2]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.8.1...v0.8.2
[0.8.1]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.8.0...v0.8.1
[0.8.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.7.6...v0.8.0
[0.7.6]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.7.5...v0.7.6
[0.7.5]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.7.4...v0.7.5
[0.7.4]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.7.3...v0.7.4
[0.7.3]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.7.2...v0.7.3
[0.7.2]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.7.1...v0.7.2
[0.7.1]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.7.0...v0.7.1
[0.7.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.6.1...v0.7.0
[0.6.1]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.6.0...v0.6.1
[0.6.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.5.0...v0.6.0
[0.5.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.4.0...v0.5.0
[0.4.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.3.0...v0.4.0
[0.3.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.2.0...v0.3.0
[0.2.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.1.0...v0.2.0
[0.1.0]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.0.2...v0.1.0
[0.0.2]: https://github.com/nbadal/ktlint-intellij-plugin/commits/v0.0.2
[0.33.0-beta-1.2026-12-18_06-23-56]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.33.0-beta-1.2026-12-18...v0.33.0-beta-1.2026-12-18_06-23-56
[0.33.0-beta-1.2026-12-18_06-23-51]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.32.0...v0.33.0-beta-1.2026-12-18_06-23-51
[0.32.0-beta-1.2026-11-24_15-41-41]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.32.0-beta-1.2026-11-24...v0.32.0-beta-1.2026-11-24_15-41-41
[0.32.0-beta-1.2026-11-24_15-41-36]: https://github.com/nbadal/ktlint-intellij-plugin/compare/v0.31.0...v0.32.0-beta-1.2026-11-24_15-41-36
