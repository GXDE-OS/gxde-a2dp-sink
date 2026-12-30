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
 * Stores the usage/help screen information.
 */
public class UsagePrompt {
  /** The usage string. */
  public static final String PROGRAM_USAGE =
      """
      GXDE A2DP Sink Util REL 0.9.0
      USAGE:
        gxde-a2dp-sink run [--mode speaker|headset] [OPTIONS]    Kicks starts sink in foreground.
                       switch [speaker|headset]                  Switch mode while sink is running.
                       status                                    View run status.
                       stop                                      Stop the service.
                       devices                                   List paired/connected devices.
                       check                                     Check runtime environment.
                       help                                      Prints this screen.

      RUN OPTIONS:
        -m, --mode <speaker|headset>    Sets the mode as speaker or headphone.
        -n, --name <name>               Sets the bluetooth name, defaulting to 'DESKTOP UNIT'.
        -a, --adapter <ADAPTER|auto>    Specify the name of the bluetooth adapter, defaults to auto.
            --speaker <sink>            Specify the sink name for the devices for audio out.
            --mic <src>                 Specify the source microphone that sends audio to remote.
            --latency-ms <latency>      Callback audio latency in ms, defaulting to 20.
            --no-routing                No auto-establishing call audio routing for headphone mode.
            --no-wireplumber            Stop configuring WirePlumber.

      NOTICE:
        1. Use the following command to list down available sinks:
               pactl list sinks
        2. Use the following command to get default sink:
               pactl get-default-sink
        3. When you passed '--no-wireplumber', you need to ensure BlueZ roles yourself.
      """;

  /** Prints out the error message when a feature is not yet implemented. */
  public static final String ERR_NOT_IMPLED = "Sorry, this feature is not implemented yet.";

  /** Prints out the error message when a command can not be recognized. */
  public static final String ERR_COMMAND_NOT_RECOGNIZED = "Invalid command.";

  /**
   * The default constructor of the class.
   */
  public UsagePrompt() {}
}
