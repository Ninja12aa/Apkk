#!/usr/bin/env bash
# Endurece TU VPS (Debian/Ubuntu). Ejecutar como root:  bash harden-vps.sh
# - Firewall (ufw): solo SSH, HTTP y HTTPS
# - fail2ban contra fuerza bruta en SSH
# - Actualizaciones de seguridad automáticas
# - SSH: desactiva contraseña SOLO si ya tienes una llave SSH instalada (para no dejarte fuera)
set -euo pipefail
[ "$(id -u)" = 0 ] || { echo "Ejecuta como root"; exit 1; }
export DEBIAN_FRONTEND=noninteractive
apt-get update -y
apt-get install -y ufw fail2ban unattended-upgrades

# Firewall
ufw default deny incoming
ufw default allow outgoing
ufw allow 22/tcp
ufw allow 80/tcp
ufw allow 443/tcp
ufw --force enable

# fail2ban (SSH)
cat > /etc/fail2ban/jail.d/kenshin-ssh.local <<'J'
[sshd]
enabled = true
maxretry = 4
findtime = 10m
bantime = 1h
J
systemctl enable --now fail2ban
systemctl restart fail2ban

# Actualizaciones automáticas
dpkg-reconfigure -f noninteractive unattended-upgrades || true

# SSH
SSHD=/etc/ssh/sshd_config.d/99-kenshin-hardening.conf
if [ -s /root/.ssh/authorized_keys ]; then
  cat > "$SSHD" <<'S'
PermitRootLogin prohibit-password
PasswordAuthentication no
KbdInteractiveAuthentication no
MaxAuthTries 3
LoginGraceTime 20
X11Forwarding no
S
  sshd -t && systemctl reload ssh 2>/dev/null || systemctl reload sshd
  echo "SSH: contraseña DESACTIVADA (solo llave)."
else
  echo "AVISO: no hay llave SSH en /root/.ssh/authorized_keys."
  echo "No desactivé la contraseña para no dejarte fuera. Pasos:"
  echo "  1) En tu computador:  ssh-keygen -t ed25519   y luego   ssh-copy-id root@TU_IP"
  echo "  2) Prueba entrar con la llave y vuelve a ejecutar este script."
  echo "  3) CAMBIA YA tu contraseña actual con:  passwd"
fi
echo "Listo. Estado:"; ufw status verbose | head -12; fail2ban-client status sshd | head -5 || true
