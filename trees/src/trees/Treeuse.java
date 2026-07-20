package trees;

import java.util.Scanner;

public class Treeuse {

	public static TreeNode<Integer> takeInput() {
		
		Scanner s = new Scanner(System.in);
		System.out.print("enter next node");
		int n = s.nextInt();
		TreeNode<Integer> root = new TreeNode<Integer>(n);
		System.out.print("enter the number of children for "+n);
		int chilCount = s.nextInt();
		for(int i =0;i<chilCount;i++) {
			TreeNode<Integer> child=takeInput();
			root.children.add(child);
		}
		return root;
	}
	
	public static void print(TreeNode<Integer> root) {
		String s = root.data + ":";
		for(int i = 0 ;i<root.children.size();i++) {
			s = s+root.children.get(i).data + ",";
		}
		System.out.println(s);
		for(int i = 0 ;i<root.children.size();i++) {
			print(root.children.get(i));
		}
	}
	
	public static void printAK(TreeNode<Integer> root,int k) {
		int j=0;
		if(k < 0) {
			return;
		}
		if(k == 0) {
			System.out.print(j);
			return;
		}
		for(int i =0;i<root.children.size();i++) {
			printAK(root.children.get(i),k-1);
			j++;
		}
		
	}
	public static void preorder(TreeNode<Integer> root) {
		if(root == null) {
			return;
		}
		System.out.print(root.data + " ");
		for(int i =0;i<root.children.size();i++) {
			preorder(root.children.get(i));
		}
	}
	public static void postorder(TreeNode<Integer> root) {
		   if(root.children.size()==0){
	            System.out.print(root.data+" ");
	        	return;
	        }
	        for(TreeNode<Integer> child:root.children)
	        {
	            postorder(child);
	        }
	        System.out.print(root.data+" ");
	}
	
	
	
	public static void main(String[] args) {
		
//		TreeNode<Integer> root = takeInput();
//		preorder(root);
//		postorder(root);
//		printAK(root,1);
//		print(root);
		TreeNode<Integer> root = new TreeNode<Integer>(4);
		TreeNode<Integer> node1 = new TreeNode<Integer>(2);
		TreeNode<Integer> node2 = new TreeNode<Integer>(3);
		TreeNode<Integer> node3 = new TreeNode<Integer>(5);
		TreeNode<Integer> node4 = new TreeNode<Integer>(6);
		root.children.add(node1);
		root.children.add(node2);
		root.children.add(node3);
		node2.children.add(node4);
		
		System.out.print(root.children.get(1).children.get(1));
		
		
//		System.out.print(" ");
	}

}
