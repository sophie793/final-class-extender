/* Copyright (C) Avishek Gorai avishek3@myyahoo.com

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

package indie.dev.avishek;

import picocli.CommandLine;
import picocli.CommandLine.Parameters;

public class FinalClassExtender {
    @Parameters(index = "0", description = "Your class name")
    protected String myClassName;
    
    @Parameters(index = "1", description = "The class that needs to be extended.")
    protected String className;
    
    public static void main(String[] args) {
       var theProgram = new FinalClassExtender();
       new CommandLine(theProgram).parseArgs(args);
        try {
            System.out.println(Class.forName(theProgram.getClassName()));
            System.out.format("public class %s", theProgram.getMyClassName());
        } catch (ClassNotFoundException theClassNotFoundException) {
            System.out.println(theClassNotFoundException);
        }
    }

    protected String getMyClassName() {
        return myClassName;
    }

    protected FinalClassExtender setMyClassName(String myClassName) {
        this.myClassName = myClassName;
        return this;
    }

    protected String getClassName() {
        return className;
    }

    protected FinalClassExtender setClassName(String className) {
        this.className = className;
        return this;
    }
}
