import numpy as np
from sklearn.decomposition import PCA 
# Example dataset with 100 samples and 5 features
X = np.random.rand(5, 3) 
# Perform PCA using scikit-learn 
pca = PCA(n_components=2)  # Reduce to 2 dimensions 
X_pca_sklearn = pca.fit_transform(X) 
print("PCA using scikit-learn:\n", X_pca_sklearn) 