class ContactsExecutor {

    public static void main(String[] args) {

        String[] contactNames = {
            "Abhi RV Anna","Adarsh Sir Jnnce","Akash Senior","Akash Senior 2","Akhilesh Jnnce",
            "Akshakka","Amar Uncle Blr","Ammaaa","Amrutha Golden PG","Amulya Jnnce",
            "Annaaa","Appa","Appaji","Appaji 2","Appiii",
            "Appu Mama","Arjun-VIKASA SCHOOL","Arun Bro","Aruna Aunty","Arunkumar Sir Jnnce",
            "Ashaaa","Ashwini Xworkz","Bata","Bhargavi G R KVS","Bhavyaa SM 2",
            "Bhavyaaa New","Bhoomika Mami 2","Bindu Mami","Chandrashekar N","Chandru Uncle Joga",
            "Chandu KVS","Chaya Golden PG","Chaya Typing Class","Chetan Sir Edurite","Chetan Sir Edurite 2",
            "Chethakka","Chethakka Atte","Chethan Sports Sir","Chikkamma","Chikkappa 2",
            "Chinmayi S R","Chintuuu","Chiru Sir Project","Classic Botique","D",
            "Dakshyani Aunty","Deekshaaa","Deeps","Deepu mami","Dhanu Salian",
            "Dhanya Jnnce","Divya KVS","Dr.Ramya.R","Embroidery Work","Erronblack",
            "Ev Cares","Event Decor","First Year CR Jnnce","Ganesh Jnnce","Geeta Jnnce",
            "Golden PG","Harshaaa","Hemanth Anna","Hemanth Senior","Himanthraj Uncle",
            "HOD Jnnce","Home","Indushree Edurite","Jahnavi","Januuu",
            "Jashwanth Jnnce","Jemamma","Jnana Xworkz","Jyooo","KR Santosh",
            "Karan","Karthik Anna","Kavana Typing Class","Kavyaunty","Komala Aunty",
            "Kumari Aunty","Kusuma mami","Lakshmi aunty","Landline Appu","Laptop service centre ",
            "Likith Mom","Lohith Jnnce","Madhuri Jnnce","Mahanthesh","Mamatha Xworkz",
            "Mami 2","Manasa","Manjunath Sir Jnnce","Manna new","Manoj Jnnce",
            "MB","Meenamma","Meghana KVS","Mehnaaz Jnnce","Moni KVS",
            "Mukul Infosys","Muneer Uncle","Nag New","Nithin JC","NK Events",
            "Pappa","Pavan Jnnce","Pooja Golden PG","Pooja Jnnce","Poorvi",
            "Pradeep Uncle","Pragathi Jnnce","Pranati Vikasa","Pranathi Edurite","Prarthana Jnnce",
            "Prarthana P P Jnnce","Prasanna Mam Edurite","Prashanth Sir Jnnce","Prathap Uncle","Preethi Edurite",
            "Preethi Veena Aunty","Priya Edurite","Priya Tution Miss","Punith G S Jnnce","Push Sydney",
            "Raaakzzz","Raghu Paradise","Raghu Uncle","Raghuuu","RAJINI-ALKOLA-Neighbour House",
            "Rakshhh","Rakshitha Junior Edurite","Ram Uncle 2","Ramya D S","Ranjini Sis Blr",
            "Ranjita Rithwik Class Teacher","Rashi Jnnce","Ravi Uncle","Rohini Golden PG","RUCITHA Jnnce V",
            "Saanu","Sagar G P Jnnce","Sampath Sir Jnnce","Sandhya Jnnce","Saniya KVS",
            "Sanjana Jnnce","Sanjana S K Jnnce","Sanjay Uncle","Shaan Jnnce","Dr Sharan"
        };

        for(int i = 0; i < contactNames.length; i++) {
            long number = ContactsUsingSwitch.searchContactByName(contactNames[i]);
            System.out.println(contactNames[i] + " : " + number);
        }
    }
}