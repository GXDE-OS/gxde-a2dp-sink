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

import top.gxde.a2dp.sink.utils.BluetoothNameHandler;

/**
 * This class prints out the system bluetooth name reads.
 */
public class ExecGetBluetoothName {
  /**
   * The default constructor of the class.
   */
  public ExecGetBluetoothName() {}

  /**
   * Prints out the system bluetooth name reads.
   */
  public static void execReport() {
    String btName = BluetoothNameHandler.getFriendlyName();
    System.out.println("Bluetooth host friendly alias: " + btName);
  }
}
