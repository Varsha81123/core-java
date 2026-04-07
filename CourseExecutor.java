class CourseExecutor {

    public static void main(String[] args) {

        Course ref = new Course();

        boolean add;

        add = ref.addTechnology("Java");
        System.out.println(add);

        add = ref.addTechnology("Python");
        System.out.println(add);

        add = ref.addTechnology("C");
        System.out.println(add);

        add = ref.addTechnology("C++");
        System.out.println(add);

        add = ref.addTechnology("JavaScript");
        System.out.println(add);

        add = ref.addTechnology("HTML");
        System.out.println(add);

        add = ref.addTechnology("CSS");
        System.out.println(add);

        add = ref.addTechnology("Spring Boot");
        System.out.println(add);

        add = ref.addTechnology("Hibernate");
        System.out.println(add);

        add = ref.addTechnology("React");
        System.out.println(add);

        add = ref.addTechnology("Angular");
        System.out.println(add);

        add = ref.addTechnology("Node.js");
        System.out.println(add);

        add = ref.addTechnology("MySQL");
        System.out.println(add);

        add = ref.addTechnology("MongoDB");
        System.out.println(add);

        add = ref.addTechnology("Docker");
        System.out.println(add);

        add = ref.addTechnology("Kubernetes");
        System.out.println(add);

        ref.getTechnologies();
    }
}