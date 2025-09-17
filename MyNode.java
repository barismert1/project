package cis112_2025_1_e7final_visitor_Q1_common;

public class MyNode<T> implements NodeInterface<T> {
	
	private T data;
	private NodeInterface<T> left;
	private NodeInterface<T> right;

	public MyNode(T data) {
		this.data = data;
		this.left = null;
		this.right = null;
	}

	@Override
	public T data() {
		return data;
	}

	@Override
	public NodeInterface<T> left() {
		return left;
	}

	@Override
	public NodeInterface<T> right() {
		return right;
	}

	@Override
	public void setLeft(NodeInterface<T> left) {
		this.left = left;
	}

	@Override
	public void setRight(NodeInterface<T> right) {
		this.right = right;
	}

	@Override
	public void accept(VisitorInterface<T> visitor) {
		visitor.visit(this);
	}

}
