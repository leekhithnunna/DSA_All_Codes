
class LinearProbing:
    def __init__(self, size):
        self.table = [None] * size

    def hash(self, key):
        return key % len(self.table)

    def insert(self, key):
        index = self.hash(key)
        original_index = index

        while self.table[index] is not None:
            index = (index + 1) % len(self.table)
            if index == original_index:
                print("Hash table is full!")
                return

        self.table[index] = key

    def display(self):
        print(self.table)

# Example usage
hash_table = LinearProbing(10)
hash_table.insert(5)
hash_table.insert(15)
hash_table.insert(25)
hash_table.display()
    