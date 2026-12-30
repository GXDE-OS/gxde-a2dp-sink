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

import top.gxde.a2dp.sink.cli.ExecGetBluetoothName;
import top.gxde.a2dp.sink.cli.ExecRuntimeCheck;
import top.gxde.a2dp.sink.definitions.ExitCode;
import top.gxde.a2dp.sink.definitions.UsagePrompt;

/**
 * The main entry of the A2DP sink.
 */
public class Main {
  /**
   * The default constructor of the class.
   */
  public Main() {}

  /**
   * Prints out the help screen, then exit the program.
   */
  private static void printHelpAndExit() {
    System.out.println(UsagePrompt.PROGRAM_USAGE);
    System.exit(ExitCode.EXIT_OK);
  }

  /**
   * The main of the A2DP sink.
   *
   * @param args The argument.
   */
  public static void main(String[] args) {
    if (args.length == 0) {
      // Print usage out if no argument is specified.
      printHelpAndExit();
    }

    String mainCommand = args[0].toLowerCase();
    switch (mainCommand) {
      case "run" -> {
        System.out.println(UsagePrompt.ERR_NOT_IMPLED);
        System.exit(ExitCode.EXIT_SERVICE_UNAVAILABLE);
      }

      case "switch" -> {
        System.out.println(UsagePrompt.ERR_NOT_IMPLED);
        System.exit(ExitCode.EXIT_SERVICE_UNAVAILABLE);
      }

      case "status" -> {
        System.out.println(UsagePrompt.ERR_NOT_IMPLED);
        System.exit(ExitCode.EXIT_SERVICE_UNAVAILABLE);
      }

      case "stop" -> {
        System.out.println(UsagePrompt.ERR_NOT_IMPLED);
        System.exit(ExitCode.EXIT_SERVICE_UNAVAILABLE);
      }

      case "devices" -> {
        System.out.println(UsagePrompt.ERR_NOT_IMPLED);
        System.exit(ExitCode.EXIT_SERVICE_UNAVAILABLE);
      }

      case "hostname" -> {
        ExecGetBluetoothName.execReport();
        System.exit(ExitCode.EXIT_OK);
      }

      case "check" -> {
        ExecRuntimeCheck.execCheck();
        System.exit(ExitCode.EXIT_OK);
      }

      case "help" -> {
        printHelpAndExit();
      }

      default -> {
        System.err.println(UsagePrompt.ERR_COMMAND_NOT_RECOGNIZED);
        System.err.println(UsagePrompt.PROGRAM_USAGE);
        System.exit(ExitCode.EXIT_CODE_USAGE);
      }
    }
  }
}
