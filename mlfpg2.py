import numpy as np
# Sample data matrix (rows are observations, columns are features)
X = np.random.rand(5, 3)
# Center the data (subtract the mean)
X_centered = X - np.mean(X, axis=0)
# Covariance matrix
cov_matrix = np.cov(X_centered.T)
# Perform eigen-decomposition on the covariance matrix
eigenvalues, eigenvectors = np.linalg.eig(cov_matrix)
print("Eigenvalues:\n", eigenvalues)
print("Eigenvectors (Principal Components):\n", eigenvectors)
# Project the data onto the principal components
X_pca = np.dot(X_centered, eigenvectors)
print("PCA-transformed data:\n", X_pca)