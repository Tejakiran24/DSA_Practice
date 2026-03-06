class TreeNode:
    def __init__(self, data):
        self.data = data
        self.left = None
        self.right = None


def build_sample_tree():
    root = TreeNode(4)
    root.left = TreeNode(2)
    root.right = TreeNode(6)
    root.left.left = TreeNode(1)
    root.left.right = TreeNode(3)
    root.right.left = TreeNode(5)
    root.right.right = TreeNode(7)
    return root


# ---- Diameter without recursion ----
def get_diameter(root):
    if root is None:
        return 0

    stack = []
    height = {}           # stores height of each node
    last_visited = None
    curr = root
    max_diameter = 0

    while stack or curr:
        # Go to leftmost node
        if curr:
            stack.append(curr)
            curr = curr.left
        else:
            peek = stack[-1]

            # If right child exists and not processed yet
            if peek.right and last_visited != peek.right:
                curr = peek.right
            else:
                stack.pop()

                lh = height.get(peek.left, 0)
                rh = height.get(peek.right, 0)

                # Update diameter
                max_diameter = max(max_diameter, lh + rh)

                # Update height of current node
                height[peek] = 1 + max(lh, rh)

                last_visited = peek

    return max_diameter


# ---- Main ----
if __name__ == "__main__":
    root = build_sample_tree()
    print("Diameter:", get_diameter(root))  # Output: 4
