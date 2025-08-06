/*
 * Copyright (C) 2025 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.inputmethod.keyboard.layout.customizer;

import com.android.inputmethod.keyboard.layout.Turkish;
import com.android.inputmethod.keyboard.layout.expected.ExpectedKeyboardBuilder;
import com.android.inputmethod.keyboard.layout.expected.ExpectedKey.ExpectedAdditionalMoreKey;

import java.util.Locale;

/**
 * Turkiye Turkish customizer. Not to be confused with Turkic customizer.
 */
public class TurkishCustomizer extends TurkicCustomizer {
    public TurkishCustomizer(final Locale locale) { super(locale); }

    protected void setTurkishKeys(final ExpectedKeyboardBuilder builder) {
        builder
                // U+0131: "ı" LATIN SMALL LETTER DOTLESS I
                .replaceKeyOfLabel(Turkish.ROW1_8, key("\u0131", additionalMoreKey("8")))
                // U+011F: "ğ" LATIN SMALL LETTER G WITH BREVE
                .replaceKeyOfLabel(Turkish.ROW1_11, "\u011F")
                // U+00FC: "ü" LATIN SMALL LETTER U WITH DIAERESIS
                .replaceKeyOfLabel(Turkish.ROW1_12, "\u00FC")
                // U+015F: "ş" LATIN SMALL LETTER S WITH CEDILLA
                .replaceKeyOfLabel(Turkish.ROW2_10, "\u015F")
                // U+00F6: "ö" LATIN SMALL LETTER O WITH DIAERESIS
                .replaceKeyOfLabel(Turkish.ROW3_8, "\u00F6")
                // U+00E7: "ç" LATIN SMALL LETTER C WITH CEDILLA
                .replaceKeyOfLabel(Turkish.ROW3_9, "\u00E7");
    }

    @Override
    public ExpectedKeyboardBuilder setAccentedLetters(final ExpectedKeyboardBuilder builder) {
        setTurkishKeys(builder);
        return super.setAccentedLetters(builder);
    }
}
