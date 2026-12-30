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

import java.util.ArrayList;
import java.util.List;
import top.gxde.a2dp.sink.core.SinkPaths;

/**
 * This class checks the runtime environment of the program.
 */
public class CheckRuntimeEnvironment {
  /**
   * The default constructor of the class.
   */
  public CheckRuntimeEnvironment() {}

  /**
   * Do runtime path checking.
   *
   * @param paths The state file paths used for the program.
   * @return A list of {@code CheckItem} as the result of the check.
   */
  public static List<CheckItem> execCheck(SinkPaths paths) {
    List<CheckItem> resultGen = new ArrayList<>();
    resultGen.add(new CheckItem(CheckerLogLevel.OK, "Java runtime version: " + Runtime.version()));
    resultGen.add(new CheckItem(CheckerLogLevel.OK, "System name: " + System.getProperty(
        "os.name")));
    resultGen.add(new CheckItem(CheckerLogLevel.OK, "OS version: " + System.getProperty(
        "os.version")));

    return resultGen;
  }

  /**
   * Convert the runtime check result list to a human-friendly result string.
   *
   * @param items A list of runtime check result.
   * @return The runtime result as a human-friendly result string.
   */
  public static String report(List<CheckItem> items) {
    StringBuilder stringBuilder = new StringBuilder();
    stringBuilder.append("Runtime checking report: \n");

    for (CheckItem cur : items) {
      stringBuilder.append(cur.level().getMarkingText());
      stringBuilder.append(' ').append(cur.text());
      stringBuilder.append('\n');
    }

    return stringBuilder.toString().strip();
  }
}
