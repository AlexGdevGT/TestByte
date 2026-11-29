package com.ags.testbyte.data;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.ags.testbyte.R;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TransaccionAdapter extends RecyclerView.Adapter<TransaccionAdapter.TransaccionViewHolder> {

    private final List<Transaccion> lista;
    private final String TAGLOG = "TransAdap";

    private final SimpleDateFormat formatoEntrada = //2019-12-20T12:07:32.000-0600
            new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
    private final SimpleDateFormat formatoSalida =
            new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());

    public TransaccionAdapter(List<Transaccion> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public TransaccionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_registro, parent, false);
        return new TransaccionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransaccionViewHolder holder, int position) {
        Transaccion trans = lista.get(position);
        holder.tvDescripcion.setText(trans.getDescription());
        holder.tvFecha.setText(formatearFecha(trans.getDate()));

        boolean esCredito = "CREDIT".equalsIgnoreCase(trans.getType());
        String signo = esCredito ? "+" : "-";

        holder.tvMonto.setText(formatearMonto(signo,trans.getAmount().toString(), trans.getCurrency()));
        holder.tvMonto.setTextColor(ContextCompat.getColor (holder.itemView.getContext(), esCredito ? R.color.credit : R.color.debit));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class TransaccionViewHolder extends RecyclerView.ViewHolder {
        TextView tvDescripcion, tvFecha, tvMonto;

        TransaccionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDescripcion = itemView.findViewById(R.id.tv_descripcion);
            tvFecha = itemView.findViewById(R.id.tv_fecha);
            tvMonto = itemView.findViewById(R.id.tv_monto);

        }
    }

    private String formatearFecha(String fechaOriginal) {
        try {
            Date fecha = formatoEntrada.parse(fechaOriginal);
            return fecha != null ? formatoSalida.format(fecha) : fechaOriginal;
        } catch (ParseException | NullPointerException e) {
            Log.v(TAGLOG, e.toString());
            return fechaOriginal;
        }
    }

    private String formatearMonto(String signo, String amount, String currency) {
        try {
            double monto = Double.parseDouble(amount);
            String moneda = currency.equals("USD") ? "$" : currency;
            return String.format(Locale.US, "%s%s %,.2f", signo, moneda, monto);
        } catch (NumberFormatException | NullPointerException e) {
            return signo + amount + " " + currency;
        }
    }
}
