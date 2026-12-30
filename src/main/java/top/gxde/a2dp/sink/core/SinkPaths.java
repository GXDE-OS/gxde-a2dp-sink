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

package top.gxde.a2dp.sink.core;

import java.nio.file.Path;
import top.gxde.a2dp.sink.definitions.PathDef;

/**
 * The runtime state paths used for this program.
 *
 * @param stateDir        The path for status file, defaults to {@code ~/.local/state/bt-sink}.
 * @param ipcSocket       The path to the IPC UNIX domain socket in use, defaults to
 *                        {@code $XDG_RUNTIME_DIR/bt-sink/control.sock}.
 * @param wirePlumberConf The path to WirePlumber config, defaults to
 *                        {@code ~/.config/wireplumber/wireplumber.conf.d/99-bt-sink.conf}.
 */
public record SinkPaths(Path stateDir, Path ipcSocket, Path wirePlumberConf) {
  /**
   * Gets default paths for the current system.
   *
   * @return The default paths for the current system.
   */
  public static SinkPaths defaults() {
    return new SinkPaths(
        // State file goes to ~/.local/state/gxde-a2dp-sink
        Path.of(PathDef.STATE_PATH, PathDef.APPLICATION_FOLDER_NAME),

        // IPC socket goes to $XDG_RUNTIME_DIR/gxde-a2dp-sink/control.sock
        Path.of(PathDef.RUNTIME_PATH, PathDef.APPLICATION_FOLDER_NAME, "control.sock"),

        // WirePlumber config path, with 99 as a prefix to ensure the highest priority.
        Path.of(PathDef.CONFIG_PATH, "wireplumber", "wireplumber.conf.d",
                "99-gxde-a2dp-sink.conf"));
  }

  /**
   * Gets the full path of the status file.
   *
   * @return The full path of the status file.
   */
  public Path getStateFilePath() {
    return stateDir.resolve("state.properties");
  }

  /**
   * Gets the full path of backed up (original) WirePlumber config path.
   *
   * @return the full path of backed up (original) WirePlumber config path.
   */
  public Path getWirePlumberBackupPath() {
    return wirePlumberConf.resolveSibling(wirePlumberConf.getFileName() + ".bt-sink-backup");
  }
}
