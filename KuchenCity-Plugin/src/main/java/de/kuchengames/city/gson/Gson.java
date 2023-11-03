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

package de.kuchengames.city.gson;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Gson {

    private final com.google.gson.Gson gson = new com.google.gson.Gson();

    public void toJson(File file, Object value) {
        try(FileWriter fileWriter = new FileWriter(file)) {
            fileWriter.write(gson.toJson(value));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public <T> T fromJson(File file, Class<T> clazz) {
        try(FileReader fileReader = new FileReader(file)) {
            return gson.fromJson(fileReader, clazz);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
