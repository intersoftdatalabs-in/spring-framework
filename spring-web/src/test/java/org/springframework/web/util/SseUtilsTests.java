/*
 * Copyright 2002-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.web.util;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

/**
 * Tests for {@link SseUtils}.
 * @author Brian Clozel
 */
class SseUtilsTests {

	private static final String[] LINE_SEPARATORS = new String[]{"\n", "\r", "\r\n"};


	@Test
	void appendFieldValueWithoutLineSeparatorAppendsAsIs() {
		StringBuilder sb = new StringBuilder();
		sb.append("data:");
		SseUtils.appendFieldValue("data", "no newlines here", sb);
		assertThat(sb).hasToString("data:no newlines here");
	}

	@Test
	void appendFieldValueReplacesLineSeparatorWithFieldPrefix() {
		for (String newLine : LINE_SEPARATORS) {
			StringBuilder sb = new StringBuilder();
			sb.append("data:");
			SseUtils.appendFieldValue("data", "first" + newLine + "second", sb);
			assertThat(sb).hasToString("data:first\ndata:second");
		}
	}

	@Test
	void appendFieldValueUsesEmptyFieldForComments() {
		for (String newLine : LINE_SEPARATORS) {
			StringBuilder sb = new StringBuilder();
			sb.append(":");
			SseUtils.appendFieldValue("", "first" + newLine + "second", sb);
			assertThat(sb).hasToString(":first\n:second");
		}
	}

	@Test
	void assertNoLineSeparatorAcceptsPlainContent() {
		SseUtils.assertNoLineSeparator("no newlines here");
	}

	@Test
	void assertNoLineSeparatorRejectsLineSeparator() {
		for (String newLine : LINE_SEPARATORS) {
			assertThatIllegalArgumentException().isThrownBy(() ->
					SseUtils.assertNoLineSeparator("first" + newLine + "second"));
		}
	}

}
