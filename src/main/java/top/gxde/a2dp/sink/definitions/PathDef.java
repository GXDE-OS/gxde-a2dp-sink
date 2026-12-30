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

package top.gxde.a2dp.sink.definitions;

/**
 * The class holding shared paths.
 */
public class PathDef {
  /** Get home path. */
  public static final String HOME_PATH = System.getProperty("user.home");

  /** Get the config path. */
  public static final String CONFIG_PATH = ensureEnv("XDG_CONFIG_HOME", HOME_PATH + "/.config");

  /** Get state path. */
  public static final String STATE_PATH = ensureEnv("XDG_STATE_HOME", HOME_PATH + "/.local/state");

  /** Gets runtime dir of the program. */
  public static final String RUNTIME_PATH = ensureEnv("XDG_RUNTIME_DIR",
      "/tmp/gxde-a2dp-sink-" + System.getProperty("user.name"));

  /** The folder name of this program. */
  public static final String APPLICATION_FOLDER_NAME = "gxde-a2dp-sink";

  /**
   * The default constructor of the class.
   */
  public PathDef() {}

  /**
   * Get environment variable from system, or return fallback if the variable does NOT exist.
   *
   * @param name          The environment name.
   * @param fallbackValue The fallback value.
   * @return the specific environment variable from system wanted, or return fallback if the
   *         variable does NOT exist.
   */
  private static String ensureEnv(String name, String fallbackValue) {
    String resultGen = System.getenv(name);
    if (resultGen == null || resultGen.isBlank()) {
      resultGen = fallbackValue;
    }

    return resultGen;
  }
}
