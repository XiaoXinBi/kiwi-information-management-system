package com.km.framework.model.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.km.framework.model.dao.SalesChannelDAO;
import com.km.framework.model.entity.SalesChannel;
import com.km.framework.model.util.DBUtil;

public class SalesChannelDAOImpl implements SalesChannelDAO {

	@Override
	public boolean addSalesChannel(SalesChannel salesChannel) {
		DBUtil dbUtil = new DBUtil();
		String sql = "insert into sales_channel(id_channel, channel_price_strategy, info_id, channel_sales_data, channel_performance_rank, channel_status) values('" 
				+ salesChannel.getIdChannel() + "','" 
				+ salesChannel.getChannelPriceStrategy() + "','" 
				+ salesChannel.getInfoId() + "','" 
				+ salesChannel.getChannelSalesData() + "','" 
				+ salesChannel.getChannelPerformanceRank() + "','" 
				+ salesChannel.getChannelStatus() + "')";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean removeSalesChannel(String idChannel) {
		DBUtil dbUtil = new DBUtil();
		String sql = "delete from sales_channel where id_channel = '" + idChannel + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public boolean modifySalesChannel(SalesChannel salesChannel) {
		DBUtil dbUtil = new DBUtil();
		String sql = "update sales_channel set "
				+ "channel_price_strategy = '" + salesChannel.getChannelPriceStrategy() + "', "
				+ "info_id = '" + salesChannel.getInfoId() + "', "
				+ "channel_sales_data = '" + salesChannel.getChannelSalesData() + "', "
				+ "channel_performance_rank = '" + salesChannel.getChannelPerformanceRank() + "', "
				+ "channel_status = '" + salesChannel.getChannelStatus() + "' "
				+ "where id_channel = '" + salesChannel.getIdChannel() + "'";
		if(dbUtil.update(sql) > 0) {
			return true;
		}
		dbUtil.close();
		return false;
	}

	@Override
	public SalesChannel findSalesChannel(String idChannel) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from sales_channel where id_channel = '" + idChannel + "'";
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				SalesChannel c = new SalesChannel();
				c.setIdChannel(rs.getString("id_channel"));
				c.setChannelPriceStrategy(rs.getString("channel_price_strategy"));
				c.setInfoId(rs.getString("info_id"));
				c.setChannelSalesData(rs.getString("channel_sales_data"));
				c.setChannelPerformanceRank(rs.getString("channel_performance_rank"));
				c.setChannelStatus(rs.getString("channel_status"));
				return c;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<SalesChannel> findSalesChannel(SalesChannel salesChannel) {
		DBUtil dbUtil = new DBUtil();
		String sql = "select * from sales_channel where 1=1 ";
		if(salesChannel.getIdChannel()!=null && salesChannel.getIdChannel().length()>0) {
			sql += "and id_channel like '%"+salesChannel.getIdChannel()+"%' ";
		}
		List<SalesChannel> list = new ArrayList<>();
		try {
			ResultSet rs = dbUtil.query(sql);
			while(rs.next()) {
				SalesChannel c = new SalesChannel();
				c.setIdChannel(rs.getString("id_channel"));
				c.setChannelPriceStrategy(rs.getString("channel_price_strategy"));
				c.setInfoId(rs.getString("info_id"));
				c.setChannelSalesData(rs.getString("channel_sales_data"));
				c.setChannelPerformanceRank(rs.getString("channel_performance_rank"));
				c.setChannelStatus(rs.getString("channel_status"));
				list.add(c);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
}