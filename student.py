# School Management System in Python
class Student:
    def __init__(self, sid, name, grade):
        self.sid = sid
        self.name = name
        self.grade = grade
        self.fees_paid = 0
        self.fees_total = 30000

    def pay_fees(self, amount):
        self.fees_paid += amount

    def remaining_fees(self):
        return self.fees_total - self.fees_paid

    def display(self):
        print(f"ID: {self.sid} | Name: {self.name} | Grade: {self.grade} | "
              f"Fees Paid: {self.fees_paid} | Remaining: {self.remaining_fees()}")


class Teacher:
    def __init__(self, tid, name, salary):
        self.tid = tid
        self.name = name
        self.salary = salary

    def display(self):
        print(f"ID: {self.tid} | Name: {self.name} | Salary: {self.salary}")


class School:
    def __init__(self):
        self.students = []
        self.teachers = []

    def add_student(self):
        sid = int(input("Enter Student ID: "))
        name = input("Enter Student Name: ")
        grade = input("Enter Class/Grade: ")
        student = Student(sid, name, grade)
        self.students.append(student)
        print("Student added successfully!")

    def add_teacher(self):
        tid = int(input("Enter Teacher ID: "))
        name = input("Enter Teacher Name: ")
        salary = int(input("Enter Salary: "))
        teacher = Teacher(tid, name, salary)
        self.teachers.append(teacher)
        print("Teacher added successfully!")

    def pay_fees(self):
        sid = int(input("Enter Student ID: "))
        for s in self.students:
            if s.sid == sid:
                amount = int(input("Enter Fees Amount: "))
                s.pay_fees(amount)
                print("Fees paid successfully!")
                return
        print("Student not found!")

    def show_students(self):
        if not self.students:
            print("No students available.")
        else:
            print("\n--- Student List ---")
            for s in self.students:
                s.display()

    def show_teachers(self):
        if not self.teachers:
            print("No teachers available.")
        else:
            print("\n--- Teacher List ---")
            for t in self.teachers:
                t.display()

    def total_fees_collected(self):
        total = sum(s.fees_paid for s in self.students)
        print("Total Fees Collected:", total)


def main():
    school = School()

    while True:
        print("\n===== SCHOOL MANAGEMENT SYSTEM =====")
        print("1. Add Student")
        print("2. Add Teacher")
        print("3. Pay Student Fees")
        print("4. Show All Students")
        print("5. Show All Teachers")
        print("6. Show Total Fees Collected")
        print("7. Exit")

        choice = input("Enter your choice (1-7): ")

        if choice == "1":
            school.add_student()
        elif choice == "2":
            school.add_teacher()
        elif choice == "3":
            school.pay_fees()
        elif choice == "4":
            school.show_students()
        elif choice == "5":
            school.show_teachers()
        elif choice == "6":
            school.total_fees_collected()
        elif choice == "7":
            print("Exiting School Management System...")
            break
        else:
            print("Invalid choice! Please try again.")


# Run the program
main()
