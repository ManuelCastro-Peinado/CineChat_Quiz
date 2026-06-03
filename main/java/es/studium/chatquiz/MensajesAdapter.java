package es.studium.chatquiz;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
public class MensajesAdapter extends RecyclerView.Adapter<MensajesAdapter.ViewHolder> {
    private List<Mensaje> mensajes;
    public MensajesAdapter(List<Mensaje> mensajes) {
        this.mensajes = mensajes;
    }
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_mensaje, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Mensaje mensaje = mensajes.get(position);
        holder.tvUsername.setText(mensaje.getUsername());
        holder.tvContenido.setText(mensaje.getContenido());
        holder.tvFecha.setText(mensaje.getFechaCreacion());
    }
    @Override
    public int getItemCount() {
        return mensajes.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvUsername;
        TextView tvContenido;
        TextView tvFecha;
        public ViewHolder(View itemView) {
            super(itemView);
            tvUsername = itemView.findViewById(R.id.tvUsername);
            tvContenido = itemView.findViewById(R.id.tvContenido);
            tvFecha = itemView.findViewById(R.id.tvFecha);
        }
    }
}