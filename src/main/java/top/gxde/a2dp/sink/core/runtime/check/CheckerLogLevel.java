/* Copyright (C) 2026 CharOfString <root@charofstring.cc>
 *
 * This program is free software: you can redistribute it and/or modify it under the terms of the
 * GNU General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without
 * even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU
 * General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License along with this program. If
 * not, see <https://www.gnu.org/licenses/>.
 */

package top.gxde.a2dp.sink.core.runtime.check;

/**
 * Enum that defines the log level of runtime environment checker.
 */
public enum CheckerLogLevel {
  /** Represents OK for an item. */
  OK("[ OK ]"),

  /** Represents "needs attention" for an item. */
  WARNING("[WARN]"),

  /** Represents fail for an item. */
  FAIL("[FAIL]"),

  /** Represents info field for an item. */
  INFO("[INFO]");

  /** The log status text. */
  private final String markingText;

  /**
   * The constructor that puts a status text.
   *
   * @param markingText The status text to be put.
   */
  CheckerLogLevel(String markingText) {
    this.markingText = markingText;
  }

  /**
   * Gets the status text of the enum.
   *
   * @return The status text of the enum.
   */
  public String getMarkingText() {
    return markingText;
  }
}
