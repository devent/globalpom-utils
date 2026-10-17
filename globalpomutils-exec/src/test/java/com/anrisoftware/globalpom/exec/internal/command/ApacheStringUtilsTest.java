/*
 * Copyright 2014-2026 Erwin Müller <erwin.mueller@anrisoftware.com>
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.anrisoftware.globalpom.exec.internal.command;

import org.apache.commons.exec.util.StringUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @see StringUtils
 *
 * @author Erwin Mueller, erwin.mueller@deventm.org
 * @since 1.11
 */
public class ApacheStringUtilsTest {

    @ParameterizedTest
    @CsvSource(
        value = {
            "EMPTY,EMPTY",
            "aaa,aaa",
            "`\"aaa\"`,aaa",
            "aaa bbb,`\"aaa bbb\"`",
            "`\"aaa bbb\"`,`\"aaa bbb\"`",
            "`'aaa'`,aaa",
            "`'aaa bbb'`,`\"aaa bbb\"`",
            "`'aaa' bbb`,`\"'aaa' bbb\"`",
            "`aaa' bbb`,`\"aaa' bbb\"`"
        },
        quoteCharacter = '`'
    )
    void quote_argument(String a, String quoted) {
        a = a.equals("EMPTY") ? "" : a;
        quoted = quoted.equals("EMPTY") ? "" : quoted;

        String res = StringUtils.quoteArgument(a);
        assertEquals(quoted, res);
    }

    @Test
    void special_quote_argument() {
        String a = "aaa\" bbb";
        String quoted = "'aaa\" bbb'";

        String res = StringUtils.quoteArgument(a);
        assertEquals(quoted, res);
    }
}
