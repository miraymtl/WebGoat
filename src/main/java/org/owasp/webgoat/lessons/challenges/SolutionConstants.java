/*
 * SPDX-FileCopyrightText: Copyright © 2017 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.lessons.challenges;

public final class SolutionConstants {

  private SolutionConstants() {
    throw new UnsupportedOperationException("Utility class");
  }

  // TODO should be random generated when starting the server
  public static final String PASSWORD = "!!webgoat_admin_1234!!";
}
