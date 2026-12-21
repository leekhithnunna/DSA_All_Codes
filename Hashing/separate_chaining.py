
class SeparateChaining:
    def __init__(self, size):
        self.table = [[] for _ in range(size)]

    def hash(self, key):
        return key % len(self.table)

    def insert(self, key):
        index = self.hash(key)
        self.table[index].append(key)

    def display(self):
        for i, bucket in enumerate(self.table):
            print(f"Bucket {i}: {bucket}")

# Example usage
hash_table = SeparateChaining(10)
hash_table.insert(5)
hash_table.insert(15)
hash_table.insert(25)
hash_table.display()
    