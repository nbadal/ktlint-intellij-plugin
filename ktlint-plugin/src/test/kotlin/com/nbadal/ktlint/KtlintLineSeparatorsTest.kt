package com.nbadal.ktlint

import org.assertj.core.api.Assertions.assertThat
import org.junit.Test

class KtlintLineSeparatorsTest {
    @Test
    fun `test Given CRLF line endings then they are normalized to LF`() {
        val code = "plugins {\r\n    kotlin(\"jvm\")\r\n}\r\n"

        val result = normalizeLineSeparators(code)

        assertThat(result).isEqualTo("plugins {\n    kotlin(\"jvm\")\n}\n")
    }

    @Test
    fun `test Given CR line endings then they are normalized to LF`() {
        val code = "val a = 1\rval b = 2\r"

        val result = normalizeLineSeparators(code)

        assertThat(result).isEqualTo("val a = 1\nval b = 2\n")
    }

    @Test
    fun `test Given mixed line endings then all are normalized to LF`() {
        val code = "a\r\nb\rc\nd"

        val result = normalizeLineSeparators(code)

        assertThat(result).isEqualTo("a\nb\nc\nd")
    }

    @Test
    fun `test Given LF line endings then the text is unchanged`() {
        val code = "val a = 1\nval b = 2\n"

        val result = normalizeLineSeparators(code)

        assertThat(result).isEqualTo(code)
    }
}
