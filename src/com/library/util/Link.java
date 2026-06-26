package com.library.util;

public class Link<T> {
    private Node<T> root;    // 链表首节点
    private int length;    // 链表长度
    private int foot = 1;    // 计数器

    private class Node<T> {
        private T data;    // 对象
        private Node<T> nextNode;    // 下一个节点

        public Node(T data){
            this.data = data;
        }

        // 内层添加节点
        private boolean addNode(Node<T> newNode) {
            if (this.nextNode == null) {
                this.nextNode = newNode;
                length++;
                return true;
            } else {
                return this.nextNode.addNode(newNode);
            }
        }

        // 内层遍历打印链表
        private void traveled_Through_Node() {
            System.out.println(this.data.toString());
            if (this.nextNode != null) {
                this.nextNode.traveled_Through_Node();
            } else {
                System.out.println("遍历打印结束！");
            }
        }

        // 内层删除节点
        private boolean removeNode(int index) {
            // 删除原理：如果当前节点是目标节点的上节点，就将本节点的下节点和本节点的下节点的下节点连接

            // 常规删除与表尾删除
            if (index - 1 == foot && this.nextNode.nextNode != null) {
                this.nextNode = this.nextNode.nextNode;
                length--;
                return true;
            } else if (index - 1 == foot && this.nextNode.nextNode == null) {
                this.nextNode = null;
                length--;
                return true;
            }

            // 遍历至最后一个节点
            if (this.nextNode == null) {
                return false;
            } else {
                foot++;
                return this.nextNode.removeNode(index);
            }
        }

        // 内层转换数组
        private void toArrayNode(T[] retArray) {
            retArray[foot++] = this.data;
            if (this.nextNode != null) {
                this.nextNode.toArrayNode(retArray);
            }
        }
    }

    // 外层添加节点
    public boolean add(T data) {
        Node<T> newNode = new Node<>(data);
        if (this.root == null) {
            this.root = newNode;
            length++;
            return true;
        } else {
            return this.root.addNode(newNode);
        }
    }

    // 外层遍历打印链表
    public void traveled_Through() {
        if (root == null) {
            System.out.println("链表为空，无法打印！");
        } else {
            root.traveled_Through_Node();
        }
    }

    // 外层删除节点
    public boolean remove(int index) {
        foot = 1;
        if (index == 0) {
            this.root = this.root.nextNode;
            length--;
            return true;
        } else if (index == 1){
            this.root.nextNode = this.root.nextNode.nextNode;
            length--;
            return true;
        } else {
            return this.root.nextNode.removeNode(index);
        }
    }

    // 外层转换数组
    public T[] toArray(T[] retArray) {
        if (this.root == null) {
            return retArray;
        } else {
            foot = 0;
            this.root.toArrayNode(retArray);
            return retArray;
        }
    }

    // 返回链表长度
    public int linkLength() {
        return length;
    }
}