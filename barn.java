class Hillstations {
    void location() {
        System.out.println("location is:");
    }

    void famousfor() {
        System.out.println("famous for:");
    }

    class manali extends Hillstations {
        void location() {
            System.out.println("manali is in Himachal Pradesh");
        }

        void famousfor() {
            System.out.println("it is famous for Hadimba temple and adventure sports");
        }
    }

    class Mussrole extends Hillstations {
        void location() {
            System.out.println("Mussrole is in Uttarakhand");
        }

        void famousfor() {
            System.out.println("it is famous for education institutes");
        }
    }

    class Gulmarg extends Hillstations {
        void location() {
            System.out.println("Gulmarg is in Jammu and Kashmir");
        }

        void famousfor() {
            System.out.println("it is famous for skiing");
        }
    }

    class main {
        public static void Main(String[] args) {
            Hillstations A = new Hillstations();
            Hillstations.manali M = new Hillstations().new manali();

            Hillstations.Mussrole Mu = new Hillstations().new Mussrole();

            Hillstations.Gulmarg G = new Hillstations().new Gulmarg();

            A.location();
            A.famousfor();
            M.location();
            M.famousfor();
            Mu.location();
            Mu.famousfor();
            G.location();
            G.famousfor();
        }
    }
}