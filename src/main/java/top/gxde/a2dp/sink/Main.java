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

package top.gxde.a2dp.sink;

import top.gxde.a2dp.sink.definitions.ExitCode;
import top.gxde.a2dp.sink.definitions.UsagePrompt;

/**
 * The main entry of the A2DP sink.
 */
public class Main {

  /**
   * The main of the A2DP sink.
   *
   * @param args The argument.
   */
  public static void main(String[] args) {
    if (args.length == 0) {
      // Print usage out if no argument is specified.
      System.out.println(UsagePrompt.PROGRAM_USAGE);
      System.exit(ExitCode.EXIT_OK);
    }
  }
}
