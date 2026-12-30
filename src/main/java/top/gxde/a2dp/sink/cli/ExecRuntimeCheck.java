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

package top.gxde.a2dp.sink.cli;

import top.gxde.a2dp.sink.core.SinkPaths;
import top.gxde.a2dp.sink.core.runtime.check.CheckRuntimeEnvironment;

/**
 * This class executes runtime checking for CLI interface.
 */
public class ExecRuntimeCheck {
  /**
   * The default constructor of the class.
   */
  public ExecRuntimeCheck() {}

  /**
   * Executes runtime check and prints the result out to the screen.
   */
  public static void execCheck() {
    System.out.println(CheckRuntimeEnvironment.report(CheckRuntimeEnvironment.execCheck(
        SinkPaths.defaults())));
  }
}
