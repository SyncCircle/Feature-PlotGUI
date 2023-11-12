/*
 * Copyright (c) 2023 - present | LuciferMorningstarDev <contact@lucifer-morningstar.dev>
 * Copyright (c) 2023 - present | kuchengames.de <contact@kuchengames.de>
 * Copyright (c) 2023 - present | kuchengames.de team and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package de.kuchengames.city.file;

import com.plotsquared.core.plot.PlotId;
import org.bukkit.Material;

public class File {

    public static class PlotSetting {
        public PlotId plotId;

        public String name;

        public Material icon;

        public PlotSetting(PlotId plotId, String name, Material icon) {
            this.plotId = plotId;
            this.name = name;
            this.icon = icon;
        }

        public PlotId getPlotId() {
            return plotId;
        }

        public String getName() {
            return name;
        }

        public Material getIcon() {
            return icon;
        }

        public void setPlotId(PlotId plotId) {
            this.plotId = plotId;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setIcon(Material icon) {
            this.icon = icon;
        }
    }
}
