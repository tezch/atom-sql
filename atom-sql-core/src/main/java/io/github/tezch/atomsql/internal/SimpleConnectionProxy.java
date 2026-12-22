package io.github.tezch.atomsql.internal;

import java.sql.Blob;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.NClob;
import java.sql.SQLException;

import io.github.tezch.atomsql.AtomSqlException;
import io.github.tezch.atomsql.ConnectionProxy;

/**
 * {@link ConnectionProxy}の簡易実装クラスです。
 * @author tezch
 */
public class SimpleConnectionProxy implements ConnectionProxy {

	private final Connection con;

	/**
	 * 唯一のコンストラクタです。
	 * @param con
	 */
	public SimpleConnectionProxy(Connection con) {
		this.con = con;
	}

	@Override
	public Blob createBlob() {
		try {
			return con.createBlob();
		} catch (SQLException e) {
			throw new AtomSqlException(e);
		}
	}

	@Override
	public Clob createClob() {
		try {
			return con.createClob();
		} catch (SQLException e) {
			throw new AtomSqlException(e);
		}
	}

	@Override
	public NClob createNClob() {
		try {
			return con.createNClob();
		} catch (SQLException e) {
			throw new AtomSqlException(e);
		}
	}
}
