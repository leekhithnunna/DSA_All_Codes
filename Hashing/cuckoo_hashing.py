
class CuckooHashing:
    def __init__(self, size):
        self.table1 = [None] * size
        self.table2 = [None] * size
        self.size = size

    def hash1(self, key):
        return key % self.size

    def hash2(self, key):
        return (key // self.size) % self.size

    def insert(self, key):
        index1 = self.hash1(key)
        if self.table1[index1] is None:
            self.table1[index1] = key
        else:
            kicked_out = self.table1[index1]
            self.table1[index1] = key
            self.rehash(kicked_out)

    def rehash(self, key):
        index2 = self.hash2(key)
        if self.table2[index2] is None:
            self.table2[index2] = key
        else:
            kicked_out = self.table2[index2]
            self.table2[index2] = key
            self.insert(kicked_out)

    def display(self):
        print("Table 1:", self.table1)
        print("Table 2:", self.table2)

# Example usage
hash_table = CuckooHashing(10)
hash_table.insert(5)
hash_table.insert(15)
hash_table.insert(25)
hash_table.display()
    