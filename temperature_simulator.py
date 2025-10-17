import websocket
import json
import time
import random
from datetime import datetime

class TemperatureSimulator:
    def __init__(self, device_id="DEVICE-001", server_url="ws://localhost:8080/ws/device"):
        self.device_id = device_id
        self.server_url = server_url
        self.ws = None
        self.running = False
        
    def on_message(self, ws, message):
        try:
            data = json.loads(message)
            print(f"收到服务器回复: {data}")
        except json.JSONDecodeError:
            print(f"收到服务器消息: {message}")
    
    def on_error(self, ws, error):
        print(f"连接错误: {error}")
    
    def on_close(self, ws, close_status_code, close_msg):
        print("连接已关闭")
        self.running = False
    
    def on_open(self, ws):
        print("WebSocket连接已建立！")
        self.running = True

        self.send_temperature_data()
    
    def send_temperature_data(self):
        while self.running and self.ws:
            try:
                temperature = round(random.uniform(20.0, 30.0), 1)
                timestamp = datetime.now().strftime("%Y-%m-%d %H:%M:%S")
                message = {
                    "deviceId": self.device_id,
                    "temperature": temperature,
                    "timestamp": timestamp
                }
                self.ws.send(json.dumps(message))
                print(f"发送温度数据: {temperature}°C - {timestamp}")
                time.sleep(5)
                
            except Exception as e:
                print(f"发送数据错误: {e}")
                break
    
    def start(self):
        print("=" * 50)
        print(f"设备ID: {self.device_id}")
        print(f"服务器地址: {self.server_url}")
        print("=" * 50)
        try:
            self.ws = websocket.WebSocketApp(
                self.server_url,
                on_message=self.on_message,
                on_error=self.on_error,
                on_close=self.on_close,
                on_open=self.on_open
            )
            self.ws.run_forever()
        except Exception as e:
            print(f"启动错误: {e}")
        finally:
            if self.ws:
                self.ws.close()

def main():
    device_id = input("设备ID (默认: DEVICE-001): ").strip()
    if not device_id:
        device_id = "DEVICE-001"
    server_url = input("服务器地址 (默认: ws://localhost:8080/ws/device): ").strip()
    if not server_url:
        server_url = "ws://localhost:8080/ws/device"
    simulator = TemperatureSimulator(device_id, server_url)
    simulator.start()

if __name__ == "__main__":
    main()
