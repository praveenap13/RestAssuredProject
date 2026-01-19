package classes;

import lombok.Getter;

import java.util.Date;

public final class Employee {
        private final String name;
        @Getter
        private final Date joiningDate;

        public Employee(String name, Date joiningDate) {
            this.name = name;
            this.joiningDate = new Date(); // storing reference directly
        }

    }


