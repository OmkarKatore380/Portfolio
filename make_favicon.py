import struct, zlib, os

def make_favicon(path):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    # Minimal 1x1 blue pixel PNG
    def png_chunk(name, data):
        c = zlib.crc32(name + data) & 0xffffffff
        return struct.pack('>I', len(data)) + name + data + struct.pack('>I', c)

    ihdr = struct.pack('>IIBBBBB', 1, 1, 8, 2, 0, 0, 0)
    raw  = b'\x00\x1e\x30\xf3'   # blue pixel
    idat = zlib.compress(raw)
    png  = (b'\x89PNG\r\n\x1a\n'
            + png_chunk(b'IHDR', ihdr)
            + png_chunk(b'IDAT', idat)
            + png_chunk(b'IEND', b''))

    # ICO header + directory + PNG data
    ico = (struct.pack('<HHH', 0, 1, 1)           # ICO header
           + struct.pack('<BBBBHHII', 1,1,0,0,1,32,len(png),22)  # dir entry
           + png)
    with open(path, 'wb') as f:
        f.write(ico)

make_favicon('src/main/resources/static/assets/images/favicon.ico')
print('favicon.ico created')
