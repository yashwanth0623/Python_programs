import numpy as np
# Random matrix for SVD
B = np.random.rand(4, 3)
# Perform SVD
U, S, VT = np.linalg.svd(B)
print("U matrix:\n", U)
print("Singular values:\n", S)
print("V^T matrix:\n", VT)
# Reconstruct the matrix B from U, S, and VT
Sigma = np.zeros((4, 3))
Sigma[:3, :3] = np.diag(S)
B_reconstructed = np.dot(U, np.dot(Sigma, VT))
print("Reconstructed matrix:\n", B_reconstructed)