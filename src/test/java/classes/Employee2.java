package classes;


import java.util.Date;

public final class Employee2 {
        private final String name;
        private final Date joiningDate;

        public Employee2(String name, Date joiningDate) {
            this.name = name;
            this.joiningDate = new Date(joiningDate.getTime()); // copy
        }

        public Date getJoiningDate() {
            return new Date(joiningDate.getTime()); // copy again
        }
}
