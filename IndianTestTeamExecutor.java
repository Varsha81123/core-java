class IndianTestTeamExecutor {

    public static void main(String[] args) {

        IndianTestTeam ref = new IndianTestTeam();

        boolean add;

        add = ref.addPlayer("Rohit Sharma");
        System.out.println(add);

        add = ref.addPlayer("Yashasvi Jaiswal");
        System.out.println(add);

        add = ref.addPlayer("Shubman Gill");
        System.out.println(add);

        add = ref.addPlayer("Virat Kohli");
        System.out.println(add);

        add = ref.addPlayer("KL Rahul");
        System.out.println(add);

        add = ref.addPlayer("Rishabh Pant");
        System.out.println(add);

        add = ref.addPlayer("Ravindra Jadeja");
        System.out.println(add);

        add = ref.addPlayer("Ravichandran Ashwin");
        System.out.println(add);

        add = ref.addPlayer("Jasprit Bumrah");
        System.out.println(add);

        add = ref.addPlayer("Mohammed Siraj");
        System.out.println(add);

        add = ref.addPlayer("Kuldeep Yadav");
        System.out.println(add);

        add = ref.addPlayer("Shardul Thakur");
        System.out.println(add);

        ref.getPlayers();
    }
}