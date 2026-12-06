package semestr1.practice11;

public class SimpleArrayList {
    private Object[] data = new Object[10];
    private int size = 0;

    public void add(Object element){
        if(size == data.length){
            int newCapacity = data.length + data.length /2;
            Object[] newData = new Object[newCapacity];
            System.arraycopy(data, 0, newData, 0, data.length);
            data = newData;
        }
    }

    public Object get(int index){
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + ", size " + size);
        }
        return data[index];
    }
    public int size() {
        return size;
    }
        public int getCapacity() {
            return data.length;
        }
    }

