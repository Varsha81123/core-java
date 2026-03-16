class Hospital {
    static String doctorNames[] = {
        "Dr. Rajesh", "Dr. Priya", "Dr. Kiran", "Dr. Ananya",
        "Dr. Ramesh", "Dr. Sneha", "Dr. Arjun", "Dr. Kavya",
        "Dr. Mohan", "Dr. Pooja"
    };

    public static void getDoctorNames() {
        System.out.println("Invoking method getDoctorNames");
        for(String doctor : doctorNames) {
            System.out.println(doctor);
        }
        System.out.println("End of getDoctorNames");
    }
}