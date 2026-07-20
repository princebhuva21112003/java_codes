package binaryTrees;
import java.util.Scanner;
public class binarytreeuse {

	public static BinaryTreeNode<Integer> takeInput(Scanner s){
		int rootData;
		System.out.println("Enter root data");
		rootData = s.nextInt();
		if(rootData == -1) {
			return null;
		}
		BinaryTreeNode<Integer> root = new BinaryTreeNode<>(rootData);
		root.left = takeInput(s);
		root.right = takeInput(s);
		return root;
	}
	public static void printTree(BinaryTreeNode<Integer> root) {
		if(root == null) {
			return;
		}
		String toBeprinted = root.data + " ";
		if(root.left != null) {
			toBeprinted = root.data + " ";
		}
		if(root.right != null) {
			toBeprinted = root.data + " ";
		}
		System.out.print(toBeprinted);
		printTree(root.left);
		printTree(root.right);
	}
	
	public static void main(String[] args) {
//		BinaryTreeNode<Integer> root = new BinaryTreeNode<>(1);
//		BinaryTreeNode<Integer> node1 = new BinaryTreeNode<>(1);
//		root.left = node1;
//		BinaryTreeNode<Integer> node2 = new BinaryTreeNode<>(1);
//		root.right = node2;
		Scanner s = new Scanner(System.in);
		BinaryTreeNode<Integer> root = takeInput(s);
		printTree(root);
		s.close();
		
	}

}
