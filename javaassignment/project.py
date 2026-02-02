import pandas as pd
import numpy as np
import matplotlib.pyplot as plt
from sklearn.decomposition import PCA
from sklearn.preprocessing import StandardScaler

# Take user input for file path
file_path = input("Enter the path of your CSV file: ")
df = pd.read_csv(file_path)

# Display column names for user to select features and target
print("Available columns:", df.columns.tolist())
feature_cols = input("Enter feature column names separated by commas: ").split(',')
target_col = input("Enter target column name: ")

# Extract features and target
X = df[feature_cols]
y = df[target_col]

# Standardize data (make all features have the same scale)
scaler = StandardScaler()
Z = scaler.fit_transform(X)

# Take user input for number of principal components
n_components = int(input("Enter number of principal components: "))

# Apply PCA using Scikit-learn
pca = PCA(n_components=n_components)
x_pca = pca.fit_transform(Z)

# Plot PCA results if 2 components are selected
if n_components >= 2:
    plt.scatter(x_pca[:, 0], x_pca[:, 1], c=y, cmap='plasma')
    plt.xlabel('First Principal Component')
    plt.ylabel('Second Principal Component')
    plt.title('PCA Visualization')
    plt.colorbar(label=target_col)
    plt.show()
else:
    print("PCA applied. Explained variance ratio:", pca.explained_variance_ratio_)
