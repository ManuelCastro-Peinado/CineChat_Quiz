package es.studium.chatquiz;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
public class SalasAdapter extends RecyclerView.Adapter<SalasAdapter.ViewHolder> {
    private List<Sala> salas;
    private Context context;
    public SalasAdapter(List<Sala> salas, Context context) {
        this.salas = salas;
        this.context = context;
    }
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sala, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        final Sala sala = salas.get(position);
        holder.tvNombre.setText(sala.getNombreSala());
        holder.tvDescripcion.setText(sala.getDescripcion());
        holder.tvMiembros.setText(sala.getTotalMiembros() + " " + context.getString(R.string.members));
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, ChatActivity.class);
                intent.putExtra("idSala", sala.getIdSala());
                intent.putExtra("nombreSala", sala.getNombreSala());
                context.startActivity(intent);
            }
        });
    }
    @Override
    public int getItemCount() {
        return salas.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre;
        TextView tvDescripcion;
        TextView tvMiembros;
        public ViewHolder(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreSala);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvMiembros = itemView.findViewById(R.id.tvMiembros);
        }
    }
}