#E-Commerce System using OOPS
class Product:
    def __init__(self, pid, name, price):
        self.pid = pid
        self.name = name
        self.price = price

    def display(self):
        print(f"ID: {self.pid} | Name: {self.name} | Price: {self.price}")


# ---------- CUSTOMER CLASS ----------
class Customer:
    def __init__(self, cid, name):
        self.cid = cid
        self.name = name
        self.cart = []

    def add_to_cart(self, product):
        self.cart.append(product)
        print(f"{product.name} added to cart")

    def view_cart(self):
        if not self.cart:
            print("Cart is empty")
        else:
            print("\n--- Cart Items ---")
            for p in self.cart:
                p.display()

    def total_amount(self):
        return sum(p.price for p in self.cart)


# ---------- E-COMMERCE CLASS ----------
class ECommerce:
    def __init__(self):
        self.products = []

    def add_product(self, product):
        self.products.append(product)

    def show_products(self):
        print("\n--- Available Products ---")
        for p in self.products:
            p.display()

    def find_product(self, pid):
        for p in self.products:
            if p.pid == pid:
                return p
        return None


# ---------- MAIN PROGRAM ----------
def main():
    shop = ECommerce()

    # Adding products
    shop.add_product(Product(1, "Mobile", 15000))
    shop.add_product(Product(2, "Laptop", 55000))
    shop.add_product(Product(3, "Headphones", 2000))

    customer = Customer(101, "Ravi")

    while True:
        print("\n===== E-COMMERCE MENU =====")
        print("1. View Products")
        print("2. Add Product to Cart")
        print("3. View Cart")
        print("4. Checkout")
        print("5. Exit")

        choice = input("Enter choice: ")

        if choice == "1":
            shop.show_products()

        elif choice == "2":
            pid = int(input("Enter Product ID: "))
            product = shop.find_product(pid)
            if product:
                customer.add_to_cart(product)
            else:
                print("Product not found")

        elif choice == "3":
            customer.view_cart()

        elif choice == "4":
            print("\nTotal Amount to Pay:", customer.total_amount())
            print("Thank you for shopping!")
            break

        elif choice == "5":
            print("Exiting...")
            break

        else:
            print("Invalid choice!")


main()
