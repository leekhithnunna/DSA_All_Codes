
class DirectHashing:
    def __init__(self, size):
        self.table = [None] * size

    def hash(self, key):
        return key % len(self.table)

    def insert(self, key):
        index = self.hash(key)
        if self.table[index] is None:
            self.table[index] = key
        else:
            print(f"Collision at index {index}!")

    def display(self):
        print(self.table)

# Example usage
hash_table = DirectHashing(10)
hash_table.insert(5)
hash_table.insert(15)
hash_table.display()
    