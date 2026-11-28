/* Copyright (C) avishek3 avishek3@myyahoo.com

   final-class-extender is free software: you can redistribute it and/or modify
   it under the terms of the GNU General Public License as published by
   the Free Software Foundation, either version 3 of the License, or
   (at your option) any later version.

   final-class-extender is distributed in the hope that it will be useful,
   but WITHOUT ANY WARRANTY; without even the implied warranty of
   MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
   GNU General Public License for more details.

   You should have received a copy of the GNU General Public License
   along with final-class-extender.  If not, see <https://www.gnu.org/licenses/>.
*/

package indie.dev.avishek.final_class_extender;

import org.apache.commons.cli.*;

public class App {
    public static void main(String[] args) {
        var allOptions = new Options();
        var commandLineParser = new DefaultParser();

        try {
            var commandLine = commandLineParser.parse(allOptions, args);

            for (String argument : commandLine.getArgs()) {
                System.out.println(argument);
            }
        }
        catch (ParseException theParseException) {
            System.err.println(theParseException);
        }
    }
}
