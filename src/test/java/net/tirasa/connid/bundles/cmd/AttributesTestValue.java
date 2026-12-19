/**
 * Copyright (C) 2011 ConnId (connid-dev@googlegroups.com)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package net.tirasa.connid.bundles.cmd;

import org.identityconnectors.common.security.GuardedString;
import org.identityconnectors.framework.common.objects.ObjectClass;

public class AttributesTestValue extends AbstractTest {

    private static final String WRONG_USERNAME = "wronguser";

    private static final String PASSWORD = "password";

    private final GuardedString guardedPassword = new GuardedString(getPassword().toCharArray());

    private final GuardedString newGuardedPassword = new GuardedString(getNewPassword().toCharArray());

    private final GuardedString wrongGuardedPassword = new GuardedString("wrongpassword".toCharArray());

    private static final String NEW_PASSWORD = "newpassword";

    private final ObjectClass wrongObjectClass = new ObjectClass("wrongObjectClass");

    private static final String WRONG_GROUPNAME = "wronggroup";

    public String getUsername() {
        return "createtest" + randomNumber();
    }

    public String getNewUsername() {
        return "createtest" + randomNumber();
    }

    public String getWrongUsername() {
        return WRONG_USERNAME;
    }

    public GuardedString getGuardedPassword() {
        return guardedPassword;
    }

    public GuardedString getNewGuardedPassword() {
        return newGuardedPassword;
    }

    public GuardedString getWrongGuardedPassword() {
        return wrongGuardedPassword;
    }

    public String getPassword() {
        return PASSWORD;
    }

    public String getNewPassword() {
        return NEW_PASSWORD;
    }

    public ObjectClass getWrongObjectClass() {
        return wrongObjectClass;
    }

    public String getGroupName() {
        return "grouptest" + randomNumber();
    }

    public String getWrongGroupName() {
        return WRONG_GROUPNAME;
    }

    public String getNewGroupName() {
        return "grouptest" + randomNumber();
    }

    private int randomNumber() {
        return (int) (Math.random() * 100000);
    }
}
