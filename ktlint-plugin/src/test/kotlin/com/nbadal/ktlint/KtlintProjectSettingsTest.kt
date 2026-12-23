package com.nbadal.ktlint

import org.assertj.core.api.Assertions.assertThat
import org.junit.Test

class KtlintProjectSettingsTest {
    @Test
    fun `test Given persisted settings with attachToIntellijFormat disabled then loadState restores it`() {
        val persisted = KtlintProjectSettings().apply { attachToIntellijFormat = false }

        val actual = KtlintProjectSettings().apply { loadState(persisted) }

        assertThat(actual.attachToIntellijFormat).isFalse()
    }
}
