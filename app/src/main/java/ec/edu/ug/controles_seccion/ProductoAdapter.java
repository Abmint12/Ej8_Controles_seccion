package ec.edu.ug.controles_seccion;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

public class ProductoAdapter extends BaseAdapter {
    private Context context;
    private List<Producto> productos;

    public ProductoAdapter(Context context, List<Producto> productos) {
        this.context = context;
        this.productos = productos;
    }

    @Override
    public int getCount() { return productos.size(); }

    @Override
    public Object getItem(int position) { return productos.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_producto, parent, false);
        }

        ImageView ivProducto = convertView.findViewById(R.id.ivProducto);
        TextView tvNombre = convertView.findViewById(R.id.tvNombreProducto);

        Producto producto = productos.get(position);
        ivProducto.setImageResource(producto.getImagenResId());
        tvNombre.setText(producto.getNombre());

        return convertView;
    }
}