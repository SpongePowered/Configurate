/*
 * Configurate
 * Copyright (C) zml and Configurate contributors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.spongepowered.configurate.loader;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ParsingExceptionTest {

    @Test
    void caretRenderedForLastColumn() {
        final ParsingException error = new ParsingException(1, 5, "hello", "err", null);
        assertEquals(String.join(System.lineSeparator(), "[]@(line 1, col 5): err", "hello", "    ^"), error.getMessage());
    }

    @Test
    void caretNotRenderedBeyondContext() {
        final ParsingException error = new ParsingException(1, 6, "hello", "err", null);
        assertEquals(String.join(System.lineSeparator(), "[]@(line 1, col 6): err", "hello"), error.getMessage());
    }

    @Test
    void caretRenderedAtStartForColumnZero() {
        final ParsingException error = new ParsingException(1, 0, "hello", "err", null);
        assertEquals(String.join(System.lineSeparator(), "[]@(line 1, col 0): err", "hello", "^"), error.getMessage());
    }

    @Test
    void caretNotRenderedForEmptyContext() {
        final ParsingException error = new ParsingException(1, 0, "", "err", null);
        assertEquals("[]@(line 1, col 0): err" + System.lineSeparator(), error.getMessage());
    }

}
