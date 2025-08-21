package com.example.internship_tasks.app_settings.adapter
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.internship_tasks.app_settings.model.AppSettings
import com.example.internship_tasks.databinding.SettingsListBinding

class AppSettingsAdapter(var appLaunch: ArrayList<AppSettings>):  RecyclerView.Adapter<AppSettingsAdapter.MyViewHolder>() {
    class MyViewHolder(val binding: SettingsListBinding):  RecyclerView.ViewHolder(binding.root) {

    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {

        val inflater = LayoutInflater.from(parent.context)
        val binding = SettingsListBinding.inflate(inflater, parent, false)
        return MyViewHolder(binding)
    }
    override fun onBindViewHolder(holder: AppSettingsAdapter.MyViewHolder, position: Int) {
        val currentItem = appLaunch[position]
        val appNames = currentItem.appName
        holder.binding.textView20.text = appNames



    }
    override fun getItemCount(): Int {
        return appLaunch.size

    }
}