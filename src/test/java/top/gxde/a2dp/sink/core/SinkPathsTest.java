/* Copyright (C) 2026 CharOfString <root@charofstring.cc>
 *
 * This program is free software: you can redistribute it and/or modify it under the terms of the
 * GNU General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version. This program is distributed in the hope that it
 * will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or
 * FITNESS FOR A PARTICULAR PURPOSE. See the GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License along with this program. If
 * not, see <https://www.gnu.org/licenses/>.
 */

package top.gxde.a2dp.sink.core;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link SinkPaths}.
 */
class SinkPathsTest {
  /**
   * The default constructor of the class.
   */
  SinkPathsTest() {}

  /**
   * Ensures that all default paths are resolved to absolute paths.
   */
  @Test
  void defaultsShouldResolveAllPaths() {
    SinkPaths paths = SinkPaths.defaults();

    assertNotNull(paths.stateDir());
    assertNotNull(paths.ipcSocket());
    assertNotNull(paths.wirePlumberConf());
    assertTrue(paths.stateDir().isAbsolute());
    assertTrue(paths.ipcSocket().isAbsolute());
    assertTrue(paths.wirePlumberConf().isAbsolute());
  }
}
