
class HopscotchHashing:
    def __init__(self, size):
        self.table = [None] * size
        self.max_dist = 4  # Max distance to search for a slot

    def hash(self, key):
        return key % len(self.table)

    def insert(self, key):
        index = self.hash(key)

        # Try to find an empty slot within the max distance
        for i in range(self.max_dist):
            new_index = (index + i) % len(self.table)
            if self.table[new_index] is None:
                self.table[new_index] = key
                return

        print("Could not find an empty slot within the allowed distance!")

    def display(self):
        print(self.table)

# Example usage
hash_table = HopscotchHashing(10)
hash_table.insert(5)
hash_table.insert(15)
hash_table.insert(25)
hash_table.display()
    