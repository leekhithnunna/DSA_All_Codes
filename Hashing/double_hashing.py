
class DoubleHashing:
    def __init__(self, size):
        self.table = [None] * size

    def hash1(self, key):
        return key % len(self.table)

    def hash2(self, key):
        return 7 - (key % 7)

    def insert(self, key):
        index = self.hash1(key)
        step = self.hash2(key)

        while self.table[index] is not None:
            index = (index + step) % len(self.table)
            if index == self.hash1(key):
                print("Hash table is full!")
                return

        self.table[index] = key

    def display(self):
        print(self.table)

# Example usage
hash_table = DoubleHashing(10)
hash_table.insert(5)
hash_table.insert(15)
hash_table.insert(25)
hash_table.display()
    