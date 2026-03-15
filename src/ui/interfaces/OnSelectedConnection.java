package ui.interfaces;

import connection.model.MySqlConnectionConfig;

public interface OnSelectedConnection {
	public void select(MySqlConnectionConfig newConfig);
}
